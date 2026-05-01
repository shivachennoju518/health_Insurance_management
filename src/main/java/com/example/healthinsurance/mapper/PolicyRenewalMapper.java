package com.example.healthinsurance.mapper;

import com.example.healthinsurance.dto.PolicyRenewalReqDTO;
import com.example.healthinsurance.dto.PolicyRenewalResDTO;
import com.example.healthinsurance.entity.PolicyRenewal;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface PolicyRenewalMapper {
 PolicyRenewal toEntity(PolicyRenewalReqDTO policyRenewalReqDTO);
  PolicyRenewalResDTO toDto(PolicyRenewal policyRenewal);

}
