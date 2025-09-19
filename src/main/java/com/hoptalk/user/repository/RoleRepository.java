package com.hoptalk.user.repository;

import com.hoptalk.user.entities.Role;
import com.hoptalk.user.resource.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Saugat Thapaliya
 */
public interface RoleRepository extends JpaRepository<Role, Integer> {

    Role findByName(Roles name);
}
