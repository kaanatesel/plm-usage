package com.tr.plm_usage_metrics.kafka;

import com.tr.plm_usage_metrics.UsageEventService;
import com.tr.plm_usage_metrics.models.UsageEventDto;
import jdk.jfr.Name;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class KafkaUsageEventConsumer {

    @Autowired
    private UsageEventService usageEventService;

    @KafkaListener(topics = "usage-events", groupId = "metrics-service")
    public void consumeUsageEvent(UsageEventDto eventDto) {
        usageEventService.saveUsageEvent(eventDto);  // same logic as HTTP
    }
}