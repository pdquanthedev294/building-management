package com.building.security.filter;

import com.building.constant.CookieConstant;
import com.building.entity.UserEntity;
import com.building.security.cookie.CookieUtil;
import com.building.security.jwt.JwtTokenUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.util.Pair;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  @Value("${api.prefix}")
  private String apiPrefix;

  private final UserDetailsService userDetailsService;

  private final JwtTokenUtil jwtTokenUtil;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    try {
      if (isBypassToken(request)) {
        filterChain.doFilter(request, response);
        return;
      }

      String token = CookieUtil.getCookieValue(request, CookieConstant.ACCESS_TOKEN);

      if (token == null || token.isBlank()) {
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
        return;
      }

      final String email = jwtTokenUtil.extractEmail(token);

      if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        UserEntity userDetails = (UserEntity) userDetailsService.loadUserByUsername(email);

        if (jwtTokenUtil.validateToken(token, userDetails)) {
          UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null,  userDetails.getAuthorities());

          authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

          SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
      }

      filterChain.doFilter(request, response);

    } catch (Exception e) {
      response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
    }
  }

  private boolean isBypassToken(@NonNull HttpServletRequest request) {
    final List<Pair<String, String>> bypassTokens = Arrays.asList(
      Pair.of(String.format("%s/auth/users/login", apiPrefix), "POST"),
      Pair.of(String.format("%s/admin/users/forgot-password", apiPrefix), "POST"),

      Pair.of(String.format("%s/register", apiPrefix), "POST"),
      Pair.of(String.format("%s/login", apiPrefix), "POST"),
      Pair.of(String.format("%s/forgot-password", apiPrefix), "POST"),
      Pair.of(String.format("%s/password/forgot", apiPrefix), "POST"),
      Pair.of(String.format("%s/password/verify-otp", apiPrefix), "POST"),
      Pair.of(String.format("%s/password/reset", apiPrefix), "POST")
    );

    for (Pair<String, String> item : bypassTokens) {
      if (request.getServletPath().contains(item.getFirst())
        && request.getMethod().equals(item.getSecond())) {
        return true;
      }
    }

    return false;
  }
}
