package com.example.healthinsurance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.internal.Cascade;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyHolder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyHolderId;
    private String  policyHolderName;
    private String  policyHolderGender;
    private String  policyHolderAddress;
    private  String  policyHolderPhoneNo;
    @OneToMany(mappedBy="policyHolder",cascade=CascadeType.ALL)
    private List<Policy> policies;

    @OneToMany(mappedBy = "policyHolder",cascade=CascadeType.ALL)
    private List<Relationship>relationships;
}
