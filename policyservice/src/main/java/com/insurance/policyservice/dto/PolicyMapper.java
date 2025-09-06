package com.insurance.policyservice.dto;

import com.insurance.policyservice.model.Policy;

public class PolicyMapper {
//Convert Model(database)-->Dto(API)
    public static PolicyDto toDto(Policy policy){
        if(policy==null){
            return null;
        }
        return new PolicyDto(
            policy.getPolicyNumber(),
            policy.getPolicyHolderName(),
            policy.getType(),
            policy.getPremiumAmount(),
            policy.getStatus()
        );

    }
    //DTO(API)-->Database(Model)
    public static Policy toModel(PolicyDto Dto){
        if(Dto==null){
            return null;
        }
        Policy policy =new Policy();
        policy.setPolicyNumber(Dto.getPolicyNumber());
        policy.setPolicyHolderName(Dto.getPolicyHolderName());
        policy.setType(Dto.getType());
        policy.setPremiumAmount(Dto.getPremiumAmount());
        policy.setStatus(Dto.getStatus());
        return policy;
    }
}
