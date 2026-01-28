package com.etz.fundgate;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.etz.dto.Payload;
import com.etz.fundgate.exception.APICallException;
import com.etz.model.TransactionRequest;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class FundgateClient {
    
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final String fundgateBaseUrl = "http://localhost:8080/fundgate/api";
    ObjectMapper mapper = new ObjectMapper();

    
    public FundgateResponse forwardRequest(TransactionRequest request) {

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
            
            Payload payload = mapper.readValue(response.body(), Payload.class);
            return new FundgateResponse(response.statusCode(), payload);    

        } catch (Exception e) {
            throw new APICallException("Fundgate call failed");
        }
    }
}
