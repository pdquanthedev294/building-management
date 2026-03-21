package com.building.model.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDTO<T> {
  private T data;
  private String message;
  private String detail;
}
