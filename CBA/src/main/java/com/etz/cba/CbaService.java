package com.etz.cba;

import com.etz.fundgate.FundgateClient;
import com.etz.model.TransactionRequest;
import com.etz.policy.PolicyEnforcer;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
public class CbaService {
    
    @Inject
    private PolicyEnforcer policyEnforcer;

    @Inject 
    private FundgateClient fundgateClient;

    public void process (TransactionRequest request) {
        policyEnforcer.enforce(request);
        fundgateClient.process(request);
    }
}
