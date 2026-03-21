package com.building.converter.admin.building;

import com.building.entity.BuildingEntity;
import com.building.model.response.admin.building.BuildingSearchResponseDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BuildingAdminConverter {
  @Autowired
  private ModelMapper modelMapper;

  public BuildingSearchResponseDTO toBuildingSearchResponseDTO(BuildingEntity building) {
    BuildingSearchResponseDTO item = modelMapper.map(building,BuildingSearchResponseDTO.class);

    return item;
  }
}
