package com.building.exception;

public class InvalidParamException extends RuntimeException {
  public InvalidParamException(String message) {
    super(message);
  }
}
