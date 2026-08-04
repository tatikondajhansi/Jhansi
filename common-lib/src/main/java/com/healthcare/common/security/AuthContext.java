package com.healthcare.common.security;

import com.healthcare.common.exception.ForbiddenException;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.UUID;

public final class AuthContext {

    private AuthContext() {}

    public static UUID currentUserId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) throw new ForbiddenException("Authentication required");
        return (UUID) auth.getPrincipal();
    }

    public static boolean hasRole(String role) {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }

    public static void assertOwnerOrStaff(UUID ownerUserId) {
        if (hasRole("ADMIN") || hasRole("DOCTOR")) return;
        if (!currentUserId().equals(ownerUserId)) throw new ForbiddenException("Access denied");
    }
}
