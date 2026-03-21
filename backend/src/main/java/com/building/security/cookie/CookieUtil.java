package com.building.security.cookie;

import com.building.constant.CookieConstant;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CookieUtil {

  public static void addCookie(
    HttpServletResponse response,
    String name,
    String value,
    int maxAge
  ) {
    Cookie cookie = new Cookie(name, value);
    cookie.setHttpOnly(true);
    cookie.setSecure(false);
    cookie.setPath(CookieConstant.COOKIE_PATH);
    cookie.setMaxAge(maxAge);
    response.addCookie(cookie);
  }

  public static void deleteCookie(
    HttpServletResponse response,
    String name
  ) {
    Cookie cookie = new Cookie(name, "");
    cookie.setHttpOnly(true);
    cookie.setSecure(false);
    cookie.setPath(CookieConstant.COOKIE_PATH);
    cookie.setMaxAge(0);
    response.addCookie(cookie);
  }

  public static String getCookieValue(HttpServletRequest request, String name) {
    if (request.getCookies() == null) {
      return null;
    }

    for (Cookie cookie : request.getCookies()) {
      if (name.equals(cookie.getName())) {
        return cookie.getValue();
      }
    }

    return null;
  }
}