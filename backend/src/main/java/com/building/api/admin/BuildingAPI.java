package com.building.api.admin;

import com.building.constant.ApiPath;
import com.building.model.request.admin.building.AdminBuildingSearchRequestDTO;
import com.building.model.response.ResponseDTO;
import com.building.model.response.admin.building.BuildingSearchResponseDTO;
import com.building.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(ApiPath.ADMIN_BUILDINGS)
public class BuildingAPI {

  @Autowired
  private BuildingService buildingService;

  // [GET] /api/admin/buildings
  @GetMapping
  public ResponseDTO<?> getBuildings(AdminBuildingSearchRequestDTO request) {
    List<BuildingSearchResponseDTO> buildings = buildingService.findAll(request);

    Map<String, Object> result = new HashMap<>();
    result.put("buildings", buildings);

    ResponseDTO<Map<String, Object>> response = new ResponseDTO<>();
    response.setData(result);
    response.setMessage("success");
    response.setDetail("Lấy danh sách toà nhà thành công");

    return response;
  }

  // [GET] /api/buildings/{id}

  // [POST] /api/buildings

  // [PATCH] /api/buildings/{id}

}
