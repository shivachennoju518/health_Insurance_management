package com.example.healthinsurance.mapper;

import com.example.healthinsurance.dto.ClaimRequestDTO;
import com.example.healthinsurance.dto.ClaimResponseDTO;
import com.example.healthinsurance.entity.Claim;
import org.mapstruct.Mapper;
@Mapper(componentModel="spring")
public interface ClaimMapper {

     Claim toEntity(ClaimRequestDTO claimRequestDTO);
      ClaimResponseDTO toDTo(Claim claim);






}
