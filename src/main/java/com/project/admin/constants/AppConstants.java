package com.project.admin.constants;

/**
 * Application-wide constant values used for defining user roles.
 * <p>
 * This class contains static final strings representing the different
 * roles in the system: FAN, CREATOR, and ADMIN.
 * </p>
 *
 * <p><strong>Usage:</strong> These constants can be used for role-based access
 * control, authorization checks, and filtering user types in queries.</p>
 *
 * <p><strong>Example:</strong></p>
 * <pre>
 * if (user.getRole().equals(AppConstants.ROLE_ADMIN)) {
 *     // grant admin privileges
 * }
 * </pre>
 *
 * @author
 * @since  1.0
 */
public class AppConstants {

    /** Role identifier for fans. */
    public static final String ROLE_FAN = "FAN";

    /** Role identifier for content creators. */
    public static final String ROLE_CREATOR = "CREATOR";

    /** Role identifier for administrators. */
    public static final String ROLE_ADMIN = "ADMIN";
}
