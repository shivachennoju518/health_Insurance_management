package com.example.healthinsurance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String coverageType ;
    private LocalDateTime startTimestamp;
    private LocalDateTime endTimestamp;
    private double premiumAmount;
    @OneToMany(mappedBy = "policy",cascade =CascadeType.ALL)
    private List<PolicyRenewal> policyRenewals;

    @ManyToOne
    @JoinColumn(name="policyHolderId")
    private PolicyHolder policyHolder;
}
