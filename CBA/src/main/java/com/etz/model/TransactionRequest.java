package com.etz.model;

public class TransactionRequest {
    
    private final long merchantId;
    private final TransactionType transactionType;
    private final double amount;

    public TransactionRequest(long merchantId, 
                             TransactionType transactionType,
                             double amount) {
        this.merchantId = merchantId;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public long getMerchantId() {
        return merchantId;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }    
}
