package com.hoptalk.oauth;

import com.hoptalk.user.entities.User;
import com.hoptalk.user.repository.RoleRepository;
import com.hoptalk.user.repository.UserProviderRepository;
import com.hoptalk.user.repository.UserRepository;
import com.hoptalk.user.resource.AuthProvider;
import com.hoptalk.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

/**
 * @author Saugat Thapaliya
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class CustomOauth2UserService extends DefaultOAuth2UserService {

    private final UserProviderRepository userProviderRepo;

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final UserService userService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);
        String provider = userRequest.getClientRegistration().getRegistrationId().toUpperCase(); // GOOGLE, FACEBOOK
        log.info("Provider :: {}", provider);
        if (!AuthProvider.FACEBOOK.name().equalsIgnoreCase(provider)) {
            throw new OAuth2AuthenticationException(
                    new OAuth2Error("service_not_available"),
                    "Only Facebook login is supported"
            );
        }

        String providerId = oAuth2User.getName();
        log.info("Provider Id:: {}", providerId);

        String email = (String) oAuth2User.getAttributes().get("email");
        log.info("email :: {}", email);

        User user = userService.processOAuthPostLogin(email, providerId, AuthProvider.valueOf(provider));
        return new CustomUserPrincipal(user, oAuth2User.getAttributes());
    }
}
