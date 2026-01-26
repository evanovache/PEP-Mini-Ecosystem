package com.etz.cba;

import com.etz.fundgate.FundgateClient;
import com.etz.model.TransactionRequest;
import com.etz.policy.PolicyEnforcer;

public class CbaService {
    
    private final PolicyEnforcer policyEnforcer;
    private final FundgateClient fundgateClient;

    public CbaService (PolicyEnforcer policyEnforcer, 
                       FundgateClient fundgateClient) {
        this.policyEnforcer = policyEnforcer;
        this.fundgateClient = fundgateClient;
    }

    public void process (TransactionRequest request) {
        policyEnforcer.enforce(request);
        fundgateClient.process(request);
    }
}
