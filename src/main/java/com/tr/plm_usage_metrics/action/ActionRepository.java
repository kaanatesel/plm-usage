package com.tr.plm_usage_metrics.action;

import com.tr.plm_usage_metrics.models.Action;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActionRepository extends JpaRepository<Action, Long> {
    Optional<Action> findByName(String name);
}