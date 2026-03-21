package com.building.repository.custom.impl;

import com.building.entity.BuildingEntity;
import com.building.model.request.admin.building.AdminBuildingSearchRequestDTO;
import com.building.repository.custom.BuildingRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BuildingRepositoryCustomImpl implements BuildingRepositoryCustom {

  @PersistenceContext
  private EntityManager entityManager;

  @Override
  public List<BuildingEntity> findAll(AdminBuildingSearchRequestDTO request) {
    StringBuilder sql = new StringBuilder("SELECT DISTINCT b.* FROM building b ");
    sql.append(buildJoinQuery(request));
    sql.append(" WHERE b.deleted = 0 ");
    sql.append(builWhereQuery(request));

    Query query = entityManager.createNativeQuery(sql.toString(), BuildingEntity.class);
    setQueryParams(query, request);

    return query.getResultList();
  }

  private String buildJoinQuery(AdminBuildingSearchRequestDTO request) {
    StringBuilder sql = new StringBuilder();

    if (request.getStaffId() != null) {
      sql.append(" INNER JOIN assignmentbuilding ab ON ab.buildingid = b.id ");
    }

    return sql.toString();
  }

  private String builWhereQuery(AdminBuildingSearchRequestDTO request) {
    StringBuilder sql = new StringBuilder();

    if (hasText(request.getName())) {
      sql.append(" AND b.name LIKE :name ");
    }

    if (hasText(request.getDistrict())) {
      sql.append(" AND b.district = :district");
    }

    return sql.toString();
  }

  private void setQueryParams(Query query, AdminBuildingSearchRequestDTO request) {
    if (hasText(request.getName())) {
      query.setParameter("name", "%" + request.getName().trim() + "%");
    }

    if (hasText(request.getDistrict())) {
      query.setParameter("district", request.getDistrict().trim());
    }
  }

  private boolean hasText(String value) {
    return value != null && !value.trim().isEmpty();
  }
}
