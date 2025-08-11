package com.project.admin.repository;

import com.project.admin.entity.UserGrowth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Repository interface for managing {@link UserGrowth} entities.
 * <p>
 * Extends {@link JpaRepository} to provide CRUD operations and
 * custom queries for user growth tracking.
 * </p>
 */
@Repository
public interface UserGrowthRepository extends JpaRepository<UserGrowth, UUID> {

    /**
     * Retrieves a list of {@link UserGrowth} records where the recorded date
     * is after the specified date. The results are ordered by the recorded date in ascending order.
     *
     * @param sixMonthsAgo the date after which user growth records should be retrieved
     * @return a list of {@link UserGrowth} entities recorded after the given date, ordered by recorded date
     */
    List<UserGrowth> findByRecordedDateAfterOrderByRecordedDate(LocalDate sixMonthsAgo);
}
