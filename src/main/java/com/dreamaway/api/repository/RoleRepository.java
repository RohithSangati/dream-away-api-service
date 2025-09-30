package com.dreamaway.api.repository;

import com.dreamaway.api.entity.Role;
import com.dreamaway.api.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    public Role findByName(RoleName name);

}
