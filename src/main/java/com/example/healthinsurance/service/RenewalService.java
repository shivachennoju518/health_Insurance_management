package com.example.healthinsurance.service;

import com.example.healthinsurance.dto.PolicyRenewalResDTO;

public interface RenewalService {
PolicyRenewalResDTO renewalPolicy(Long policyId);
}
