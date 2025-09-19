package com.hoptalk.user.entities;

import com.hoptalk.setting.domain.AbstractEntity;
import com.hoptalk.user.resource.UserStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * @author Saugat Thapaliya
 */
@Entity
@Table(name = "users")
@Getter
@Setter
public class User extends AbstractEntity {

    private String username;  // optional if using social login only
    private String email;
    private String password;  // null if only social login
    private UserStatus status;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserProvider> providers = new HashSet<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();
}
