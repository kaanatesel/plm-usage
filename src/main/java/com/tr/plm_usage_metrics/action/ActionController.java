package com.tr.plm_usage_metrics.action;

import com.tr.plm_usage_metrics.models.UsageEventDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.tr.plm_usage_metrics.models.Action;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/action")
@AllArgsConstructor
public class ActionController {

    private final ActionRepository actionRepository;

    @PostMapping
    public ResponseEntity<String> createAction(@RequestBody ActionRequestDto dto) {
        String actionName = dto.getName().trim();

        if (actionRepository.findByName(actionName).isPresent()) {
            return ResponseEntity.badRequest().body("Action already exists");
        }

        Action action = new Action();
        action.setName(actionName);
        actionRepository.save(action);

        return ResponseEntity.ok("Action created successfully");
    }


    @GetMapping
    public List<Action> getAllActions() {
        return actionRepository.findAll();
    }
}

