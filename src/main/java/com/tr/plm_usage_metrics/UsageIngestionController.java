package com.tr.plm_usage_metrics;

import com.tr.plm_usage_metrics.models.UsageEvent;
import com.tr.plm_usage_metrics.models.UsageEventDto;
import com.tr.plm_usage_metrics.models.UsageEventResponse;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


//TODO spring annotation
@RestController
@RequestMapping("/api/usage")
@AllArgsConstructor
public class UsageIngestionController {

    private UsageEventService usageEventService;
    private UsageEventRepository usageEventRepository;

    @PostMapping
    public ResponseEntity<String> receiveUsageEvent(@RequestBody UsageEventDto dto) {
        usageEventService.saveUsageEvent(dto);
        return ResponseEntity.ok("Usage event saved");
    }

    @GetMapping
    public List<UsageEventResponse> getAllEvents() {
        return usageEventRepository.findAllByOrderByTimestampDesc()
                .stream()
                .map(UsageEventResponse::new)
                .collect(Collectors.toList());
    }
}
