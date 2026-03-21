package com.building.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Getter
@Setter
@Entity
@Table(name = "user_role")
@SQLDelete(sql = "UPDATE user_role SET deleted = true WHERE id = ?")
@SQLRestriction("deleted = false")
public class UserRoleEntity extends BaseEntity{
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userid", nullable = false)
  private UserEntity user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "roleid", nullable = false)
  private RoleEntity role;
}
