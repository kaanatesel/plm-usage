package com.tr.plm_usage_metrics;

import com.tr.plm_usage_metrics.action.ActionRepository;
import com.tr.plm_usage_metrics.models.Action;
import com.tr.plm_usage_metrics.models.UsageEvent;
import com.tr.plm_usage_metrics.models.UsageEventDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@AllArgsConstructor
public class UsageEventService {

    private final UsageEventRepository repository;

    private final ActionRepository actionRepository;

    public void saveUsageEvent(UsageEventDto dto) {
        UsageEvent event = new UsageEvent();
        event.setUserName(dto.getUserName());

        Action action = actionRepository.findByName(dto.getAction())
                .orElseThrow(() -> new IllegalArgumentException("Invalid action: " + dto.getAction()));

        event.setAction(action);
        event.setTimestamp(Instant.now());  // server-generated timestamp
        event.setMetadata(dto.getMetadata());

        repository.save(event);
    }

}
