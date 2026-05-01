package com.example.healthinsurance.controller;

import com.example.healthinsurance.dto.PolicyHolderRequestDTO;
import com.example.healthinsurance.dto.PolicyHolderResponseDTO;
import com.example.healthinsurance.entity.PolicyHolder;
import com.example.healthinsurance.service.PolicyHolderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PolicyHolderController {
    private final PolicyHolderService policyHolderService;

    public PolicyHolderController(PolicyHolderService policyHolderService) {
        this.policyHolderService = policyHolderService;

    }
    @GetMapping()
    public List<PolicyHolderResponseDTO> getAllPolicyHolder(){
        return policyHolderService.getAllPolicyHolder();
    }
    @GetMapping("/{id}")
    public PolicyHolderResponseDTO getPolicyHolderById(@PathVariable("id") Long policyholderId){
        return policyHolderService.getPolicyHolderById(policyholderId);
    }
    @PostMapping()
    public  PolicyHolderResponseDTO createPolicyHolder(@RequestBody PolicyHolderRequestDTO dto){
        return policyHolderService.createPolicyHolder(dto);
    }

    @DeleteMapping("/{id}")
    public void deletePolicyHolder(@PathVariable("id") Long policyHolderId){
              policyHolderService.deletePolicyHolder(policyHolderId);
    }

}
