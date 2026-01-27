package com.etz;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/process")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class Resource {
    
    @GET 
    public Response transact(
        @QueryParam("merchantId") int id,
        @QueryParam("service") String service
    ) {
        return Response.status(Response.Status.OK)
                       .entity(new Message("Transaction Successful"))
                       .build();
    }
}
