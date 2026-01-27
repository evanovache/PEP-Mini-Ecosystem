package com.etz;

import javax.naming.NamingException;

import com.etz.cba.CbaService;
import com.etz.db.ConnectionFactory;
import com.etz.fundgate.HttpFundgateClient;
import com.etz.fundgate.FundgateClient;
import com.etz.model.TransactionRequest;
import com.etz.model.TransactionType;
import com.etz.policy.PolicyEnforcer;

public class Main {
    public static void main(String[] args) throws NamingException {


        PolicyEnforcer policyEnforcer = new PolicyEnforcer(new ConnectionFactory());

        FundgateClient fundgateClient = new HttpFundgateClient("http://localhost:8080/fundgate/api");

        CbaService cbaService = new CbaService(policyEnforcer, fundgateClient);

        TransactionRequest request = new TransactionRequest(1, TransactionType.VAS, 100.0);

        cbaService.process(request);
    }
}
