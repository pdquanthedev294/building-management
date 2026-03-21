package com.building.enums;

public enum Status {
  ACTIVE("Hoạt động"),
  INACTIVE("Ngưng hoạt động");

  private final String label;

  Status(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
