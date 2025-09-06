package com.insurance.policyservice.service;

import com.insurance.policyservice.dto.PolicyDto;
import com.insurance.policyservice.dto.PolicyMapper;
import com.insurance.policyservice.model.Policy;
import com.insurance.policyservice.repository.PolicyRepository;

import java.util.List;
import java.util.stream.Collectors;

public class PolicyServiceImpl implements PolicyService {

    private final PolicyRepository policyRepository;
    public PolicyServiceImpl(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    @Override
    public List<PolicyDto> getAllPolicies() {
        return policyRepository.findAll()
                .stream()
                .map(PolicyMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PolicyDto getPolicyById(Long id) {
        return policyRepository.findById(id)
                .map(PolicyMapper::toDto)
                .orElse(null);
    }

    @Override
    public PolicyDto savePolicy(PolicyDto policyDto) {
        Policy policy=PolicyMapper.toModel(policyDto);
        Policy savedPolicy=policyRepository.save(policy);
        return PolicyMapper.toDto(savedPolicy);
    }

    @Override
    public void deletePolicy(Long id) {
       policyRepository.deleteById(id);
    }
}
