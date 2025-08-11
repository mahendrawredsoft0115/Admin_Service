package com.project.admin.repository;

import com.project.admin.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Repository interface for performing database operations on {@link Payment} entities.
 * <p>
 * Extends {@link JpaRepository} to provide basic CRUD operations,
 * along with custom queries for revenue calculations.
 * </p>
 *
 * @author
 * @since 1.0
 */
public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    /**
     * Retrieves the total revenue generated from all payments.
     *
     * @return Total revenue as {@link BigDecimal}. Returns {@code null} if there are no payments.
     */
    @Query("SELECT SUM(p.amount) FROM Payment p")
    BigDecimal getTotalRevenue();

    /**
     * Retrieves the total revenue generated within a specific date range.
     *
     * @param start The start date and time (inclusive).
     * @param end   The end date and time (exclusive).
     * @return Total revenue for the given date range as {@link BigDecimal}.
     *         Returns {@code null} if there are no payments in the range.
     */
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.createdAt BETWEEN :start AND :end")
    BigDecimal getRevenueBetween(LocalDateTime start, LocalDateTime end);
}
