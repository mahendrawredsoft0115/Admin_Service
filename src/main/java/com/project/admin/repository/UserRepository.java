package com.project.admin.repository;

import com.project.admin.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Repository interface for performing CRUD and custom query operations
 * on the {@link User} entity.
 * <p>
 * Extends {@link JpaRepository} to provide built-in methods for entity management.
 * </p>
 */
public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Counts the number of active users in the system.
     *
     * @return total number of users with {@code active = true}.
     */
    long countByActiveTrue();

    /**
     * Counts the number of active users filtered by a specific role.
     *
     * @param role the role to filter users by (e.g., "ADMIN", "USER").
     * @return total number of active users with the given role.
     */
    long countByActiveTrueAndRole(String role);

    /**
     * Counts the number of users created within a specific time range.
     *
     * @param start the start timestamp (inclusive).
     * @param end   the end timestamp (inclusive).
     * @return total number of users created between the specified dates.
     */
    long countByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    /**
     * Counts the number of users created within a specific time range,
     * filtered by a specific role.
     *
     * @param start the start timestamp (inclusive).
     * @param end   the end timestamp (inclusive).
     * @param role  the role to filter users by (e.g., "ADMIN", "USER").
     * @return total number of users created between the specified dates with the given role.
     */
    long countByCreatedAtBetweenAndRole(LocalDateTime start, LocalDateTime end, String role);
}
