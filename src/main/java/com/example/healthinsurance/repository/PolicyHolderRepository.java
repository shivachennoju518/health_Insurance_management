package com.example.healthinsurance.repository;

import com.example.healthinsurance.entity.PolicyHolder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyHolderRepository extends JpaRepository<PolicyHolder,Long> {
}
