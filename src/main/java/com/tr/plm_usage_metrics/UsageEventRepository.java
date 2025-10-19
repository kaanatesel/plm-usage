package com.tr.plm_usage_metrics;

import com.tr.plm_usage_metrics.models.Action;
import com.tr.plm_usage_metrics.models.UsageEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsageEventRepository extends JpaRepository<UsageEvent, Long> {
    List<UsageEvent> findAllByOrderByTimestampDesc();
}