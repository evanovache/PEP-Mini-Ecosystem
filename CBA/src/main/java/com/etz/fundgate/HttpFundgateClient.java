package com.etz.fundgate;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.etz.model.TransactionRequest;

public class HttpFundgateClient implements FundgateClient {
    
    private final HttpClient httpClient;
    private final String fundgateBaseUrl;

    public HttpFundgateClient(String fundgateBaseUrl) {
        this.httpClient = HttpClient.newHttpClient();
        this.fundgateBaseUrl = fundgateBaseUrl;
    }

    @Override 
    public FundgateResponse process(TransactionRequest request) {

        String url = fundgateBaseUrl + "/process?" + 
                     "merchantId=" + request.getMerchantId() + 
                     "&service=" + request.getTransactionType();

        HttpRequest httpRequest = HttpRequest.newBuilder()
                                  .uri(URI.create(url))
                                  .GET() 
                                  .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest, 
                                        HttpResponse.BodyHandlers.ofString());
            
            return new FundgateResponse(response.statusCode(), response.body()); 

        } catch (Exception e) {
            throw new RuntimeException("Fundgate call failed", e);
        }
    }
}
