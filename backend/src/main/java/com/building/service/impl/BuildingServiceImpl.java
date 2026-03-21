package com.building.service.impl;

import com.building.converter.admin.building.BuildingAdminConverter;
import com.building.entity.BuildingEntity;
import com.building.model.request.admin.building.AdminBuildingSearchRequestDTO;
import com.building.model.response.admin.building.BuildingSearchResponseDTO;
import com.building.repository.BuildingRepository;
import com.building.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BuildingServiceImpl implements BuildingService {
  @Autowired
  private BuildingRepository buildingRepository;

  @Autowired
  private BuildingAdminConverter buildingAdminConverter;

  @Override
  public List<BuildingSearchResponseDTO> findAll(AdminBuildingSearchRequestDTO request) {
    List<BuildingEntity> buildingEntities = buildingRepository.findAll(request);
    List<BuildingSearchResponseDTO> result = new ArrayList<>();

    for (BuildingEntity item : buildingEntities) {
      result.add(buildingAdminConverter.toBuildingSearchResponseDTO(item));
    }

    return result;
  }
}
