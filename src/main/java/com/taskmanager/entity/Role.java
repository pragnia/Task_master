package com.taskmanager.entity;

import org.springframework.security.core.GrantedAuthority;

public enum Role implements GrantedAuthority {
    ROLE_ADMIN,
    ROLE_MANAGER,
    ROLE_MEMBER;

    @Override
    public String getAuthority() {
        return this.name();
    }
}
