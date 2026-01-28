package com.etz.resource;

import com.etz.cba.CbaService;
import com.etz.fundgate.FundgateResponse;
import com.etz.model.TransactionRequest;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/transact")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

    @Inject
    private CbaService cbaService;
    
    @POST
    public Response process(TransactionRequest request) {
            
        FundgateResponse res = cbaService.process(request);
        
        return Response.status(res.getStatusCode())
                       .entity(res.getPayload())
                       .build();
    }
}
