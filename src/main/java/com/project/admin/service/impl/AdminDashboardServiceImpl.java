package com.project.admin.service.impl;

import com.project.admin.constants.AppConstants;
import com.project.admin.dto.*;
import com.project.admin.entity.UserGrowth;
import com.project.admin.repository.*;
import com.project.admin.service.AdminDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementation of the {@link AdminDashboardService} interface.
 * <p>
 * This service provides methods to fetch analytics and statistics for the admin dashboard,
 * including active users, total revenue, new user registrations, subscription counts,
 * revenue trends, and user growth trends.
 * </p>
 *
 * <p>
 * It interacts with repositories to gather real-time data from the database
 * and processes it to generate API-friendly DTO responses.
 * </p>
 *
 * @author YourName
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final RevenueRepository revenueRepository;
    private final UserGrowthRepository userGrowthRepository;

    /**
     * {@inheritDoc}
     * <p>
     * Counts total active users, active fans, and active creators.
     * </p>
     */
    @Override
    public ActiveUsersResponse getActiveUsers() {
        long total = userRepository.countByActiveTrue();
        long fans = userRepository.countByActiveTrueAndRole(AppConstants.ROLE_FAN);
        long creators = userRepository.countByActiveTrueAndRole(AppConstants.ROLE_CREATOR);

        return ActiveUsersResponse.builder()
                .totalActiveUsers(total)
                .totalFans(fans)
                .totalCreators(creators)
                .build();
    }

    /**
     * {@inheritDoc}
     * <p>
     * Calculates total revenue and compares it with the previous month's revenue
     * to determine the percentage change.
     * </p>
     */
    @Override
    public RevenueResponse getTotalRevenue() {
        BigDecimal current = paymentRepository.getTotalRevenue();
        BigDecimal lastMonth = paymentRepository.getRevenueBetween(
                LocalDateTime.now().minusMonths(1).withDayOfMonth(1),
                LocalDateTime.now().withDayOfMonth(1)
        );

        String change = "0%";
        if (lastMonth != null && lastMonth.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal diff = current.subtract(lastMonth);
            BigDecimal percent = diff.divide(lastMonth, 2, BigDecimal.ROUND_HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            change = (percent.compareTo(BigDecimal.ZERO) >= 0 ? "+" : "")
                    + percent.stripTrailingZeros().toPlainString() + "%";
        }

        return RevenueResponse.builder()
                .totalRevenue(current != null ? current : BigDecimal.ZERO)
                .changeFromLastMonth(change)
                .build();
    }

    /**
     * {@inheritDoc}
     * <p>
     * Counts the number of new users registered today, categorized by role (fan and creator).
     * </p>
     */
    @Override
    public NewUsersTodayResponse getNewUsersToday() {
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        long total = userRepository.countByCreatedAtBetween(startOfDay, endOfDay);
        long fans = userRepository.countByCreatedAtBetweenAndRole(startOfDay, endOfDay, AppConstants.ROLE_FAN);
        long creators = userRepository.countByCreatedAtBetweenAndRole(startOfDay, endOfDay, AppConstants.ROLE_CREATOR);

        return NewUsersTodayResponse.builder()
                .totalNewUsersToday(total)
                .newFansToday(fans)
                .newCreatorsToday(creators)
                .build();
    }

    /**
     * {@inheritDoc}
     * <p>
     * Counts new subscriptions made today and compares with yesterday's count
     * to calculate percentage change.
     * </p>
     */
    @Override
    public NewUserSubscriptionResponse getNewSubscriptionsToday() {
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        LocalDateTime startOfToday = today.atStartOfDay();
        LocalDateTime endOfToday = startOfToday.plusDays(1);

        LocalDateTime startOfYesterday = yesterday.atStartOfDay();
        LocalDateTime endOfYesterday = startOfYesterday.plusDays(1);

        long todayCount = subscriptionRepository.countByCreatedAtBetween(startOfToday, endOfToday);
        long yesterdayCount = subscriptionRepository.countByCreatedAtBetween(startOfYesterday, endOfYesterday);

        double percentageChange = 0.0;
        if (yesterdayCount > 0) {
            percentageChange = ((double) (todayCount - yesterdayCount) / yesterdayCount) * 100.0;
        }

        return NewUserSubscriptionResponse.builder()
                .totalNewSubscriptionsToday(todayCount)
                .percentageChangeFromYesterday(percentageChange)
                .build();
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves monthly revenue data from the repository and formats it
     * into a list of {@link RevenueTrendResponse} objects with month names and total revenue.
     * </p>
     */
    @Override
    public List<RevenueTrendResponse> getRevenueTrend() {
        List<Object[]> result = revenueRepository.fetchMonthlyRevenueTrend();

        return result.stream()
                .map(record -> {
                    int monthNumber = (Integer) record[0];
                    int year = (Integer) record[1];
                    BigDecimal totalRevenue = (BigDecimal) record[2];

                    String monthName = YearMonth.of(year, monthNumber)
                            .getMonth()
                            .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

                    return RevenueTrendResponse.builder()
                            .month(monthName + " " + year)
                            .totalRevenue(totalRevenue)
                            .build();
                })
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves user growth data for the past six months, including months with zero growth,
     * and returns it in chronological order.
     * </p>
     */
    @Override
    public List<UserGrowthResponse> getUserGrowthTrend() {
        LocalDate sixMonthsAgo = LocalDate.now().minusMonths(5).withDayOfMonth(1);
        List<UserGrowth> actualData = userGrowthRepository.findByRecordedDateAfterOrderByRecordedDate(sixMonthsAgo);

        Map<YearMonth, Long> actualMap = actualData.stream()
                .collect(Collectors.toMap(UserGrowth::getMonth, UserGrowth::getCount));

        List<UserGrowthResponse> response = new ArrayList<>();
        YearMonth current = YearMonth.now();

        for (int i = 5; i >= 0; i--) {
            YearMonth month = current.minusMonths(i);
            long count = actualMap.getOrDefault(month, 0L);

            String monthName = month.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            response.add(new UserGrowthResponse(monthName, count));
        }

        return response;
    }
}
