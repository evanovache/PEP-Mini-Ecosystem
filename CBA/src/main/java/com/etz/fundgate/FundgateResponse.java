package com.etz.fundgate;

public class FundgateResponse {
    
    private final int statusCode;
    private final String body;

    public FundgateResponse(int statusCode, String body) {
        this.statusCode = statusCode;
        this.body = body;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }
}
