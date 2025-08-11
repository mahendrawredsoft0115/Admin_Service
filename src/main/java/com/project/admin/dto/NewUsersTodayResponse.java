package com.project.admin.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NewUsersTodayResponse {
    private long totalNewUsersToday;
    private long newFansToday;
    private long newCreatorsToday;
}
