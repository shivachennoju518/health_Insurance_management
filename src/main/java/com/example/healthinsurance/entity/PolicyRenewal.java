package com.example.healthinsurance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PolicyRenewal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long renewalId;
    private LocalDateTime renewalTimeStamp;
    private String renewalStatus;
    @ManyToOne
    @JoinColumn(name="policyId")
    private Policy policy;

}
