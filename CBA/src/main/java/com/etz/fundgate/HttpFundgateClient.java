package com.etz.fundgate;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.etz.fundgate.exception.APICallException;
import com.etz.model.TransactionRequest;

import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class HttpFundgateClient implements FundgateClient {
    
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final String fundgateBaseUrl = "http://localhost:8080/fundgate/api";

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
            
            if (response.statusCode() == 404) 
                throw new APICallException("Fundgate call failed");
            
            return new FundgateResponse(response.statusCode(), response.body());    

        } catch (Exception e) {
            throw new APICallException("Fundgate call failed");
        }
    }
}
