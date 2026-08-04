package com.healthcare.patient.security;

import com.healthcare.common.exception.ForbiddenException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Helper for extracting the authenticated user and enforcing ownership rules.
 */
@Component
public class SecurityUtils {

    public UUID getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) {
            throw new ForbiddenException("Authentication required");
        }
        return (UUID) auth.getPrincipal();
    }

    public boolean isAdmin() {
        return hasRole("ADMIN");
    }

    public boolean isDoctor() {
        return hasRole("DOCTOR");
    }

    public boolean isPatient() {
        return hasRole("PATIENT");
    }

    public void assertOwnerOrStaff(UUID resourceOwnerUserId) {
        if (isAdmin() || isDoctor()) {
            return;
        }
        if (!getCurrentUserId().equals(resourceOwnerUserId)) {
            throw new ForbiddenException("Access denied to this patient resource");
        }
    }

    private boolean hasRole(String role) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            return false;
        }
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }
}
