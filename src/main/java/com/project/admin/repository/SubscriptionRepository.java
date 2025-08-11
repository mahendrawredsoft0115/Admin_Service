package com.project.admin.repository;

import com.project.admin.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Repository interface for managing {@link Subscription} entities.
 * <p>
 * Extends {@link JpaRepository} to provide standard CRUD operations
 * and additional custom query methods for subscription-related analytics.
 * </p>
 *
 * <p>
 * This repository is mainly used for retrieving subscription counts
 * within specific date ranges for dashboard and reporting purposes.
 * </p>
 *
 * @author
 * @since 1.0
 */
public interface SubscriptionRepository extends JpaRepository<Subscription, UUID> {

    /**
     * Counts the number of subscriptions created within a given date and time range.
     *
     * @param start The start date and time (inclusive).
     * @param end   The end date and time (exclusive).
     * @return The total number of subscriptions created within the specified period.
     */
    long countByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}
