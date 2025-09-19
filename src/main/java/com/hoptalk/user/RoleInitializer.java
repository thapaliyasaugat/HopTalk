package com.hoptalk.user;

import com.hoptalk.user.entities.Role;
import com.hoptalk.user.repository.RoleRepository;
import com.hoptalk.user.resource.Roles;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author Saugat Thapaliya
 */
@Slf4j
@Component
public class RoleInitializer {

    private final RoleRepository roleRepository;

    public RoleInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @PostConstruct
    public void initRoles() {
        Set<Roles> existing = roleRepository.findAll()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        Arrays.stream(Roles.values())
                .filter(roleName -> !existing.contains(roleName))
                .map(roleName -> {
                    log.info("Initializing role {}", roleName);
                    Role role = new Role();
                    role.setName(roleName);
                    return role;
                })
                .forEach(roleRepository::save);
    }
}

