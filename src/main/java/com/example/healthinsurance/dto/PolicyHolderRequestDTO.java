package com.example.healthinsurance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyHolderRequestDTO {
    private String policyHolderName;
    private String policyHolderGender;
    private String policyHolderAddress;
    private String policyHolderPhoneNo;

    // Only IDs or minimal info for relationships

}

