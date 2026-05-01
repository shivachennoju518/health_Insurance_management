package com.example.healthinsurance.mapper;

import com.example.healthinsurance.dto.PolicyHolderRequestDTO;
import com.example.healthinsurance.dto.PolicyHolderResponseDTO;
import com.example.healthinsurance.entity.PolicyHolder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel="spring")
public interface PolicyHolderMapper {
    @Mapping(target = "policyHolderId", ignore = true)
    PolicyHolder toEntity(PolicyHolderRequestDTO dto); // Request DTO → Entity
      PolicyHolderResponseDTO toResponseDTO(PolicyHolder policyHolder);// Entity → Response DTO
}
