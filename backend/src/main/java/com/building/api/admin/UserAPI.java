package com.building.api.admin;

import com.building.constant.ApiPath;
import com.building.constant.CookieConstant;
import com.building.entity.UserEntity;
import com.building.model.request.base.auth.LoginRequestBaseDTO;
import com.building.security.cookie.CookieUtil;
import com.building.security.jwt.JwtTokenUtil;
import com.building.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(ApiPath.API_AUTH)
public class UserAPI {

  @Autowired
  private UserService userService;

  @Autowired
  private JwtTokenUtil jwtTokenUtil;

  @PostMapping("/login")
  public ResponseEntity<?> login (@RequestBody  LoginRequestBaseDTO request, BindingResult result, HttpServletResponse response) {
    try {
      if (result.hasErrors()) {
        List<String> errors = result.getFieldErrors()
          .stream()
          .map(fieldError -> fieldError.getDefaultMessage())
          .toList();

        return ResponseEntity.badRequest().body(errors);
      }

      UserEntity user = userService.login(request.getEmail(), request.getPassword());

      String accessToken = jwtTokenUtil.generateAccessToken(user);

      CookieUtil.addCookie(
        response,
        CookieConstant.ACCESS_TOKEN,
        accessToken,
        CookieConstant.ACCESS_TOKEN_MAX_AGE
      );

      return ResponseEntity.ok("Đăng nhập thành công");
    } catch (Exception ex) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
  }

  @PostMapping("/logout")
  public ResponseEntity<?> logout(HttpServletResponse response) {
    CookieUtil.deleteCookie(response, CookieConstant.ACCESS_TOKEN);
    return ResponseEntity.ok("Đăng xuất thành công");
  }

  @GetMapping("/me")
  public ResponseEntity<?> me(Authentication authentication) {
    try {
      UserEntity user = (UserEntity) authentication.getPrincipal();

      Map<String, Object> data = new HashMap<>();
      data.put("email", user.getEmail());
      data.put("roles", user.getUserRoles().stream()
        .map(role -> role.getRole().getCode())
        .toList());

      data.put("authorities", user.getUserRoles().stream()
        .flatMap(role -> role.getRole().getPermissions().stream())
        .map(permission -> permission.getCode())
        .distinct()
        .toList());

      return ResponseEntity.ok(data);
    } catch (Exception ex) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
    }
  }
}
