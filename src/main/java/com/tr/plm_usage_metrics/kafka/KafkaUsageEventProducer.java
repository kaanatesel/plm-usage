package com.tr.plm_usage_metrics.kafka;

import com.tr.plm_usage_metrics.models.UsageEventDto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class KafkaUsageEventProducer {

    @Autowired
    private KafkaTemplate<String, UsageEventDto> kafkaTemplate;

    private final String topicName = "usage-events";

    public void sendTestEvent(UsageEventDto dto) {
        kafkaTemplate.send(topicName, dto);
    }
}