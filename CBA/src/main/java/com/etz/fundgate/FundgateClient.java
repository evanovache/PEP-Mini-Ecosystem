package com.etz.fundgate;

import com.etz.model.TransactionRequest;

public interface FundgateClient {
    FundgateResponse process(TransactionRequest request);
}
