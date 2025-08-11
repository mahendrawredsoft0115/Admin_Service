package com.project.admin.repository;

import com.project.admin.entity.Payment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for retrieving revenue-related analytics from {@link Payment} data.
 * <p>
 * Extends {@link CrudRepository} to provide basic CRUD operations,
 * and contains custom queries for calculating monthly revenue trends.
 * </p>
 *
 * <p>
 * This repository focuses on revenue data where payments have been successfully completed
 * (i.e., {@code isPaid = true}).
 * </p>
 *
 * @author
 * @since 1.0
 */
public interface RevenueRepository extends CrudRepository<Payment, UUID> {

    /**
     * Fetches the monthly revenue trend.
     * <p>
     * This query groups payment amounts by month and year for all successful payments,
     * returning the results in descending order of year and month.
     * </p>
     *
     * @return A list of {@code Object[]} where:
     *         <ul>
     *             <li>Index 0 → Month number (Integer)</li>
     *             <li>Index 1 → Year number (Integer)</li>
     *             <li>Index 2 → Total revenue for that month (BigDecimal)</li>
     *         </ul>
     */
    @Query("SELECT FUNCTION('MONTH', p.createdAt) AS month, FUNCTION('YEAR', p.createdAt) AS year, SUM(p.amount) " +
            "FROM Payment p WHERE p.isPaid = true " +
            "GROUP BY FUNCTION('YEAR', p.createdAt), FUNCTION('MONTH', p.createdAt) " +
            "ORDER BY year DESC, month DESC")
    List<Object[]> fetchMonthlyRevenueTrend();
}
