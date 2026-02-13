package com.eventify.backend.security.currentuser;

import com.eventify.backend.dto.other.Role;
import com.eventify.backend.security.principal.UserPrincipal;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityCurrentUser implements CurrentUser {

    private UserPrincipal getPrincipal() {
        Authentication authentication = SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new AuthenticationCredentialsNotFoundException("User is not authenticated");
        }

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof UserPrincipal userPrincipal)) {
            throw new AccessDeniedException("User is not authenticated");
        }

        return userPrincipal;
    }

    @Override
    public Long getId() {
        return getPrincipal().getId();
    }

    @Override
    public String getEmail() {
        return getPrincipal().getUsername();
    }

    @Override
    public Role getRole() {
        return getPrincipal().getRole();
    }

    @Override
    public boolean isAdmin() {
        return getRole() == Role.ADMIN;
    }
}
