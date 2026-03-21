package com.building.service;

import com.building.model.request.admin.building.AdminBuildingSearchRequestDTO;
import com.building.model.response.admin.building.BuildingSearchResponseDTO;

import java.util.List;

public interface BuildingService {
  List<BuildingSearchResponseDTO> findAll(AdminBuildingSearchRequestDTO request);
}
