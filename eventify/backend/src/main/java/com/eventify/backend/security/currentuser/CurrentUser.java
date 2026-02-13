package com.eventify.backend.security.currentuser;

import com.eventify.backend.dto.other.Role;

public interface CurrentUser {
    Long getId();
    String getEmail();
    Role getRole();
    boolean isAdmin();
}
