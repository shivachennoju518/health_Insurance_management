package com.example.healthinsurance.dto;

import com.example.healthinsurance.entity.Policy;
import com.example.healthinsurance.entity.Relationship;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyHolderResponseDTO {

    private Long policyHolderId;
    private String policyHolderName;
    private String policyHolderGender;
    private String policyHolderAddress;
    private String policyHolderPhoneNo;




}
