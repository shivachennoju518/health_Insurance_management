package com.example.healthinsurance.mapper;

import com.example.healthinsurance.dto.PolicyRequestDTO;
import com.example.healthinsurance.dto.PolicyResponseDTO;
import com.example.healthinsurance.entity.Policy;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PolicyMapper {
      Policy toEntity(PolicyRequestDTO policyRequestDTO);
        PolicyResponseDTO toDTO(Policy policy);

}
