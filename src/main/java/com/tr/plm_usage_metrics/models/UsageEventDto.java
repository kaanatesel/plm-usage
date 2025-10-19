package com.tr.plm_usage_metrics.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsageEventDto {
    private String userName;
    private String action;
    private String metadata;
}

