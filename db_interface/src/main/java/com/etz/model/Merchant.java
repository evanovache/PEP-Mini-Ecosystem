package com.etz.model;

import java.time.LocalDateTime;

public class Merchant {
    
    private int merchantId;
    private String name;
    private String bankCode;
    private String fundgateId;
    private LocalDateTime createdAt;

    public int getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(int merchantId) {
        this.merchantId = merchantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getFundgateId() {
        return fundgateId;
    }

    public void setFundgateId(String fundgateId) {
        this.fundgateId = fundgateId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }    
}
