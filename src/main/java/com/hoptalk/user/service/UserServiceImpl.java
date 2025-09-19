package com.hoptalk.user.service;

import com.hoptalk.user.entities.User;
import com.hoptalk.user.entities.UserProvider;
import com.hoptalk.user.repository.RoleRepository;
import com.hoptalk.user.repository.UserProviderRepository;
import com.hoptalk.user.repository.UserRepository;
import com.hoptalk.user.resource.AuthProvider;
import com.hoptalk.user.resource.Roles;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * @author Saugat Thapaliya
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserProviderRepository userProviderRepo;

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    @Transactional
    public User processOAuthPostLogin(String email, String providerId, AuthProvider provider) {
        Optional<UserProvider> existingProvider = userProviderRepo.findByProviderAndProviderId(provider, providerId);

        if (existingProvider.isPresent()) {
            log.info("Existing user :: {}", existingProvider.get().getUser());

            return existingProvider.get().getUser();
        } else {
            User user = userRepository.findByEmail(email)
                    .orElseGet(() -> {
                        User newUser = new User();
                        newUser.setEmail(email);
                        newUser.getRoles().add(roleRepository.findByName(Roles.ROLE_USER));
                        return userRepository.save(newUser);
                    });

            UserProvider userProvider = new UserProvider();
            userProvider.setProvider(provider);
            userProvider.setProviderId(providerId);
            userProvider.setUser(user);

            user.getProviders().add(userProvider);
            return userRepository.save(user);
        }
    }

}
