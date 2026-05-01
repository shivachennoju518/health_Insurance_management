package com.example.healthinsurance.repository;

import com.example.healthinsurance.entity.Relationship;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RelationshipRepository extends JpaRepository<Relationship,Long> {
}
