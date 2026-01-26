package com.etz.fundgate;

import com.etz.model.TransactionRequest;

public interface FundgateClient {
    void process(TransactionRequest request);
}
