package com.insurance.policyservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolicyDto {
    private String policyNumber;
    private String policyHolderName;
    private String type;
    private Double premiumAmount;
    private String status;

    public PolicyDto(String policyNumber) {
    }
}
