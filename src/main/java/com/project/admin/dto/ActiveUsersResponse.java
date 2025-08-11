package com.project.admin.dto;

import lombok.Builder;
import lombok.Data;

/**
 * DTO representing active user statistics.
 */
@Data
@Builder
public class ActiveUsersResponse {
    private long totalActiveUsers;
    private long totalFans;
    private long totalCreators;
}
