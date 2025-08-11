package com.project.admin.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO for total revenue data.
 */
@Data
@Builder
public class RevenueResponse {
    private BigDecimal totalRevenue;
    private String changeFromLastMonth; // e.g. "+12%"
}
