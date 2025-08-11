package com.project.admin.dto;

import lombok.Builder;
import lombok.Data;

/**
 * DTO for today's new subscriptions.
 */
@Data
@Builder
public class NewUserSubscriptionResponse {
    private long totalNewSubscriptionsToday;
    private double percentageChangeFromYesterday;
}
