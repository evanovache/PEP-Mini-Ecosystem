package com.etz.model;

public class TransactionRequest {
    
    private long merchantId;
    private TransactionType transactionType;
    private double amount;

    public TransactionRequest() {}
    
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
    
    public void setMerchantId(int merchantId) {
        this.merchantId = merchantId;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
