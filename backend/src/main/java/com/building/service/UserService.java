package com.building.service;

import com.building.entity.UserEntity;

public interface UserService {
  UserEntity login(String email, String password) throws Exception;
}
