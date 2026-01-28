package com.etz.fundgate;

import com.etz.dto.Payload;

public class FundgateResponse {
    
    private final int statusCode;
    private final Payload payload;

    public FundgateResponse(int statusCode, Payload payload) {
        this.statusCode = statusCode;
        this.payload = payload;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public Payload getPayload() {
        return payload;
    }
}
