package com.tr.plm_usage_metrics.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsageEventResponse {
    private Long id;
    private String userName;
    private String actionName;
    private Instant timestamp;
    private String metadata;

    public UsageEventResponse(UsageEvent event) {
        this.id = event.getId();
        this.userName = event.getUserName();
        this.actionName = event.getAction().getName(); // force fetch
        this.timestamp = event.getTimestamp();
        this.metadata = event.getMetadata();
    }
}