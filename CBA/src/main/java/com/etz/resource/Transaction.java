package com.etz.resource;

import com.etz.cba.CbaService;
import com.etz.db.ConnectionFactory;
import com.etz.fundgate.FundgateClient;
import com.etz.fundgate.HttpFundgateClient;
import com.etz.model.TransactionRequest;
import com.etz.model.TransactionType;
import com.etz.policy.PolicyEnforcer;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/transact")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class Transaction {

    PolicyEnforcer policyEnforcer = new PolicyEnforcer(new ConnectionFactory());
    FundgateClient fundgateClient = new HttpFundgateClient("http://localhost:8080/fundgate/api");
    CbaService cbaService = new CbaService(policyEnforcer, fundgateClient);
    
    @POST
    public Response process(TransactionRequest request) {
            cbaService.process(request);
        
        return Response.status(Response.Status.OK)
                       .entity(new MessageResponse("Transaction Successful"))
                       .build();
    }
}
