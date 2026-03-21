package com.building.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@Getter
@Setter
@Entity
@Table(name = "user")
@SQLDelete(sql = "UPDATE user SET deleted = true WHERE id = ?")
@SQLRestriction("deleted = false")
public class UserEntity extends BaseEntity implements UserDetails {
  @Column(name = "username", nullable = false, unique = true, length = 50)
  private String username;

  @JsonIgnore
  @Column(name = "password", nullable = false, length = 60)
  private String password;

  @Column(name = "fullname", length = 150)
  private String fullname;

  @Column(name = "phone", length = 20)
  private String phone;

  @Column(name = "email", length = 120)
  private String email;

  @Column(name = "avatar")
  private String avatar;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<UserRoleEntity> userRoles = new HashSet<>();

  @OneToMany(mappedBy = "staff", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<AssignmentBuildingEntity> assignments = new HashSet<>();

  @OneToMany(mappedBy = "staff", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<AssignmentCustomerEntity> assignmentCustomers = new HashSet<>();

  @OneToMany(mappedBy = "staff", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<TransactionEntity> transactions = new HashSet<>();

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    List<GrantedAuthority> authorities = new ArrayList<>();

    for (UserRoleEntity ur : userRoles) {
      RoleEntity role = ur.getRole();
      authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getCode()));

      for (PermissionEntity permission : role.getPermissions()) {
        authorities.add(new SimpleGrantedAuthority(permission.getCode()));
      }
    }
    return authorities;
  }

  @Override
  public String getUsername() {

    return this.email;
  }
}
