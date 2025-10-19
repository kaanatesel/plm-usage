package com.tr.plm_usage_metrics.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "actions")
@Data
public class Action {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;
}
