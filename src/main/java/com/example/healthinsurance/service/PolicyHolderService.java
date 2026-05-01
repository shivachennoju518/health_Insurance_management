package com.example.healthinsurance.service;

import com.example.healthinsurance.dto.PolicyHolderRequestDTO;
import com.example.healthinsurance.dto.PolicyHolderResponseDTO;
import com.example.healthinsurance.entity.PolicyHolder;

import java.util.List;

public interface PolicyHolderService {
    PolicyHolderResponseDTO createPolicyHolder(PolicyHolderRequestDTO dto);
    List<PolicyHolderResponseDTO> getAllPolicyHolder();
    PolicyHolderResponseDTO  getPolicyHolderById(Long policyHolderId);
    void deletePolicyHolder(Long policyHolderId);

}
