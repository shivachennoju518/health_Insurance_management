package com.example.healthinsurance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Relationship {
    @Id
    @GeneratedValue
    private Long personId;
    private String personRelation;
    private String personName;
    private String personGender;
    private String DOB;
    @OneToMany(mappedBy="relationship",cascade =CascadeType.ALL)
        private List<Claim> claims;
    @ManyToOne
    @JoinColumn(name="policyHolderId")
    private PolicyHolder policyHolder;
}
