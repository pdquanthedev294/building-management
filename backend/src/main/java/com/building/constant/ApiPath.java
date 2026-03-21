package com.building.constant;

public final class ApiPath {

  private ApiPath() {
  }

  public static final String API_ADMIN = "/api/admin";
  public static final String API_CLIENT = "/api/client";
  public static final String API_PUBLIC = "/api/public";
  public static final String API_AUTH = "/api/auth/users";

  public static final String ADMIN_BUILDINGS = API_ADMIN + "/buildings";
  public static final String ADMIN_USERS = API_ADMIN + "/users";
  public static final String ADMIN_ROLES = API_ADMIN + "/roles";
  public static final String ADMIN_TRANSACTIONS = API_ADMIN + "/transactions";
}