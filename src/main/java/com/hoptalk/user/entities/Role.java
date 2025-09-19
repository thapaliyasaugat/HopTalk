package com.hoptalk.user.entities;

import com.hoptalk.setting.domain.AbstractEntity;
import com.hoptalk.user.resource.Roles;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Saugat Thapaliya
 */
@Entity
@Table(name = "roles")
@Getter
@Setter
public class Role extends AbstractEntity {

    @Enumerated(EnumType.STRING)
    private Roles name;

}

