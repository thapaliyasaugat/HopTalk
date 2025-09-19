package com.hoptalk.user.entities;

import com.hoptalk.setting.domain.AbstractEntity;
import com.hoptalk.user.resource.AuthProvider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Saugat Thapaliya
 */
@Entity
@Table(name = "user_provider")
@Getter
@Setter
public class UserProvider extends AbstractEntity {

    @Enumerated(EnumType.STRING)
    private AuthProvider provider; // GOOGLE, FACEBOOK

    private String providerId; // unique ID from provider (sub from Google, id from Facebook)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
