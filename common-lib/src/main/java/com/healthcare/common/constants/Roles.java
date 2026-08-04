package com.healthcare.common.constants;

/**
 * Role constants for RBAC across the healthcare platform.
 * Each role maps to a Spring Security authority with the ROLE_ prefix.
 */
public final class Roles {

    public static final String ADMIN = "ROLE_ADMIN";
    public static final String DOCTOR = "ROLE_DOCTOR";
    public static final String PATIENT = "ROLE_PATIENT";

    public static final String ADMIN_NAME = "ADMIN";
    public static final String DOCTOR_NAME = "DOCTOR";
    public static final String PATIENT_NAME = "PATIENT";

    private Roles() {
        throw new UnsupportedOperationException("Utility class");
    }
}
