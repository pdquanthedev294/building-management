package com.building.constant;

public class CookieConstant {
  public static final String ACCESS_TOKEN = "accessToken";
  public static final int ACCESS_TOKEN_MAX_AGE = 15 * 60; // 15 phút

  public static final String REFRESH_TOKEN = "refreshToken";
  public static final int REFRESH_TOKEN_MAX_AGE = 7 * 24 * 60 * 60; // 7 ngày

  public static final String COOKIE_PATH = "/";
}