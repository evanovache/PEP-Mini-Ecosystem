package com.etz.fundgate;

import com.etz.model.TransactionRequest;

public class FakeFundgateClient implements FundgateClient {
    
    @Override
    public void process(TransactionRequest request) {
        System.out.println(
            "Fundgate processed " + 
            request.getTransactionType() + 
            " for merchant " + 
            request.getMerchantId()
        );
    }
}
