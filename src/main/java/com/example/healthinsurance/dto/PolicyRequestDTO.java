package com.example.healthinsurance.dto;

import com.example.healthinsurance.entity.PolicyHolder;
import com.example.healthinsurance.entity.PolicyRenewal;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.time.LocalDateTime;
import java.util.List;

public class PolicyRequestDTO {

    private  String coverageType ;
    private LocalDateTime startTimestamp;
    private LocalDateTime endTimestamp;
    private double premiumAmount;


}
