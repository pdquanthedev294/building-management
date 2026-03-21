package com.building.repository.custom;

import com.building.entity.BuildingEntity;
import com.building.model.request.admin.building.AdminBuildingSearchRequestDTO;

import java.util.List;

public interface BuildingRepositoryCustom {
  List<BuildingEntity> findAll(AdminBuildingSearchRequestDTO request);
}
