package com.tr.plm_usage_metrics.kafka;

import com.tr.plm_usage_metrics.models.UsageEventDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka/test")
@AllArgsConstructor
public class KafkaTestProducerController {

    private KafkaUsageEventProducer producer;

    @PostMapping
    public ResponseEntity<String> sendTestEvent(@RequestBody UsageEventDto dto) {
        producer.sendTestEvent(dto);
        return ResponseEntity.ok("Test message sent to Kafka.");
    }
}
