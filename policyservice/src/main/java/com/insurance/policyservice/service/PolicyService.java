package com.insurance.policyservice.service;

import com.insurance.policyservice.dto.PolicyDto;

import java.util.List;

public interface PolicyService {
    List<PolicyDto> getAllPolicies();
    PolicyDto getPolicyById(Long id);
    PolicyDto savePolicy(PolicyDto policyDTO);
    void deletePolicy(Long id);
}
