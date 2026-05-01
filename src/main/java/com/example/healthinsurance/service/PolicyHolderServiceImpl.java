//package com.example.healthinsurance.service;
//
//import com.example.healthinsurance.dto.PolicyHolderRequestDTO;
//import com.example.healthinsurance.dto.PolicyHolderResponseDTO;
//import com.example.healthinsurance.entity.PolicyHolder;
//import com.example.healthinsurance.repository.PolicyHolderRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class PolicyHolderServiceImpl implements PolicyHolderService{
//private final PolicyHolderRepository policyHolderRepository;
//  public PolicyHolderServiceImpl(PolicyHolderRepository policyHolderRepository){
//      this.policyHolderRepository=policyHolderRepository;
//  }
//  @Override
//  public List<PolicyHolderResponseDTO> getAllPolicyHolder(){
//return policyHolderRepository.findAll();
//  }
//  @Override
//  public PolicyHolderResponseDTO getPolicyHolderById(Long policyHolderId){
//      return policyHolderRepository.findById(policyHolderId).orElse(null);
//  }
//  @Override
//    public PolicyHolderResponseDTO createPolicyHolder(PolicyHolderRequestDTO dto){
//      return policyHolderRepository.save(dto);
//  }
//  @Override
//    public void deletePolicyHolder(Long policyHolderId){
//      PolicyHolder policyHolder=policyHolderRepository.findById(policyHolderId).orElse(null);
//      if (policyHolder!= null) {
//          policyHolderRepository.delete(policyHolder);
//      }
//
//  }
//}
package com.example.healthinsurance.service;

import com.example.healthinsurance.dto.PolicyHolderRequestDTO;
import com.example.healthinsurance.dto.PolicyHolderResponseDTO;
import com.example.healthinsurance.entity.PolicyHolder;
import com.example.healthinsurance.mapper.PolicyHolderMapper;
import com.example.healthinsurance.repository.PolicyHolderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolicyHolderServiceImpl implements PolicyHolderService {

    private final PolicyHolderRepository policyHolderRepository;
    private final PolicyHolderMapper policyHolderMapper;

    public PolicyHolderServiceImpl(PolicyHolderRepository policyHolderRepository,
                                   PolicyHolderMapper policyHolderMapper) {
        this.policyHolderRepository = policyHolderRepository;
        this.policyHolderMapper = policyHolderMapper;
    }

    @Override
    public List<PolicyHolderResponseDTO> getAllPolicyHolder() {
        return policyHolderRepository.findAll()
                .stream()
                .map(policyHolderMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PolicyHolderResponseDTO getPolicyHolderById(Long policyHolderId) {
        return policyHolderRepository.findById(policyHolderId)
                .map(policyHolderMapper::toResponseDTO)
                .orElse(null);
    }

    @Override
    public PolicyHolderResponseDTO createPolicyHolder(PolicyHolderRequestDTO dto) {
        PolicyHolder entity = policyHolderMapper.toEntity(dto);
        PolicyHolder saved = policyHolderRepository.save(entity);
        return policyHolderMapper.toResponseDTO(saved);
    }

    @Override
    public void deletePolicyHolder(Long policyHolderId) {
        policyHolderRepository.deleteById(policyHolderId);
    }
}