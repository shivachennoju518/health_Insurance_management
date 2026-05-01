package com.example.healthinsurance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long claimId;
    private LocalDateTime ClaimTimeStamp;
    private double Amount;
    private String claimStatus;
    @ManyToOne
    @JoinColumn(name="personId")
    private Relationship relationship;

}
