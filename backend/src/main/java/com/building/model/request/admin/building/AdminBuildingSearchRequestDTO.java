package com.building.model.request.admin.building;

import com.building.enums.Status;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AdminBuildingSearchRequestDTO {
  private String name;
  private Long floorArea;
  private String district;
  private String ward;
  private String street;
  private Long numberOfBasement;
  private String direction;
  private Long level;
  private Long areaFrom;
  private Long areaTo;
  private Long rentPriceFrom;
  private Long rentPriceTo;
  private Long staffId;
  private List<String> types;
  private Status status;
  private String sort;

  private int page = 1;
  private int limit = 10;
}
