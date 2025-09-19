package com.hoptalk.user.repository;

import com.hoptalk.user.entities.UserProvider;
import com.hoptalk.user.resource.AuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

/**
 * @author Saugat Thapaliya
 */
public interface UserProviderRepository extends JpaRepository<UserProvider, Long> {

    @Query("SELECT up FROM UserProvider up WHERE up.provider = :authProvider and up.providerId = :providerId")
    Optional<UserProvider> findByProviderAndProviderId(@Param("authProvider") AuthProvider authProvider, @Param("providerId") String providerId);
}
