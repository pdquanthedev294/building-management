package com.building.service.impl;

import com.building.entity.UserEntity;
import com.building.exception.DataNotFoundException;
import com.building.repository.UserRepository;
import com.building.security.jwt.JwtTokenUtil;
import com.building.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
  @Autowired
  private UserRepository userRepository;

  @Autowired
  private AuthenticationManager authenticationManager;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Override
  public UserEntity login(String email, String password) throws Exception {
    Optional<UserEntity> optionalUser = userRepository.findByEmail(email);

    if (optionalUser.isEmpty()) {
      throw new DataNotFoundException("Email hoặc password không đúng");
    }

    UserEntity existingUser = optionalUser.get();

    if (!passwordEncoder.matches(password, existingUser.getPassword())) {
      throw new BadCredentialsException("Email hoặc password không đúng");
    }

    UsernamePasswordAuthenticationToken authenticationToken =  new UsernamePasswordAuthenticationToken(email, password);

    authenticationManager.authenticate(authenticationToken);

    return existingUser;
  }
}
