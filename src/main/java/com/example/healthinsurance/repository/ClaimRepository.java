package com.example.healthinsurance.repository;

import com.example.healthinsurance.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository< Claim,Long> {
}
