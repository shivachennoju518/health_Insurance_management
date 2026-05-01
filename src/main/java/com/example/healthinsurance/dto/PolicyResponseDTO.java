package com.example.healthinsurance.dto;

import java.time.LocalDateTime;

public class PolicyResponseDTO {


    private Long id;
    private String coverageType;
    private LocalDateTime startTimestamp;
    private LocalDateTime endTimestamp;
    private double premiumAmount;
}