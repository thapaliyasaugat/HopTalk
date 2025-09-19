package com.hoptalk.user.service;

import com.hoptalk.user.resource.AuthProvider;
import com.hoptalk.user.entities.User;

/**
 * @author Saugat Thapaliya
 */
public interface UserService {
    User processOAuthPostLogin(String email, String providerId, AuthProvider provider);
}
