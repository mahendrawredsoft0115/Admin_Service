package com.project.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class RevenueTrendResponse {
    private String month;
    private BigDecimal totalRevenue;
}
