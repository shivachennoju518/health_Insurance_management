package com.example.healthinsurance.repository;

import com.example.healthinsurance.entity.PolicyRenewal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRenewalRepository extends JpaRepository<PolicyRenewal,Long> {
}
