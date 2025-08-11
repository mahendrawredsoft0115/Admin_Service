package com.project.admin.dto;
//package com.project.admin.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserGrowthResponse {
    private String month;
    private long count;
}
