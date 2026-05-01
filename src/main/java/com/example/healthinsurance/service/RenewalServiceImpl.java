package com.example.healthinsurance.service;

import com.example.healthinsurance.dto.PolicyRenewalResDTO;
import com.example.healthinsurance.entity.Policy;
import com.example.healthinsurance.entity.PolicyRenewal;
import com.example.healthinsurance.mapper.PolicyRenewalMapper;
import com.example.healthinsurance.repository.PolicyRenewalRepository;
import com.example.healthinsurance.repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RenewalServiceImpl implements RenewalService{
    private final PolicyRepository policyRepository;
    private final PolicyRenewalRepository renewalRepository;

    public RenewalServiceImpl(PolicyRepository policyRepository,
                              PolicyRenewalRepository renewalRepository) {
        this.policyRepository = policyRepository;
        this.renewalRepository = renewalRepository;
    }

    @Override
     public PolicyRenewalResDTO renewalPolicy(Long policyId){

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() ->
                        new RuntimeException("Policy not found"));

        PolicyRenewal renewal = new PolicyRenewal();

        renewal.setRenewalTimeStamp(LocalDateTime.now());
        renewal.setRenewalStatus("SUCCESS");
        renewal.setPolicy(policy);

        policy.setEndTimestamp(policy.getEndTimestamp().plusYears(1));

        renewalRepository.save(renewal);

        policyRepository.save(policy);

        return PolicyRenewalMapper.toDto(renewal);


    }
}
