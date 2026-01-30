package com.etz.controller;

import java.util.List;

import com.etz.dao.PolicyDAO;
import com.etz.dto.DecisionRequest;
import com.etz.dto.MessageResponse;
import com.etz.exception.AlreadyExistsException;
import com.etz.exception.NotFoundException;
import com.etz.model.Policy;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/policies")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PolicyResource {

    @Inject
    private PolicyDAO policyDAO;
    
    @POST
    public Response addPolicy(Policy policy) {
        if(policyDAO.exists(policy.getMerchantId(), policy.getServiceId()))
            throw new AlreadyExistsException("Policy Already Exists");

        int id = policyDAO.add(policy);
        Policy p = policyDAO.find(id);
        MessageResponse m = MessageResponse.policy("Policy Added Successfully", p);

        return Response.status(Response.Status.CREATED) 
                       .entity(m)
                       .build();
    }

    @PATCH 
    public Response setDecision(DecisionRequest request) {
        if (request.getDecision() == policyDAO.getDecision(request.getPolicyId())) {
            MessageResponse m = MessageResponse.message("Decision is already " + request.getDecision());
            return Response.status(Response.Status.CONFLICT)
                           .entity(m)
                           .build();
        }
        
        policyDAO.update(request.getPolicyId(), request.getDecision());
        Policy p = policyDAO.find(request.getPolicyId());
        MessageResponse m = MessageResponse.policy("Decision Updated Successfully", p);
        return Response.status(Response.Status.OK)
                       .entity(m)
                       .build();
    }


    @GET 
    public Response listAllPolicies() {
        List<Policy> policies = policyDAO.listAll();

        return Response.ok(policies).build();
    }


    @GET 
    @Path("/{id}")
    public Response findPolicy(@PathParam("id") int id) {
        Policy policy = policyDAO.find(id);

        return Response.ok(policy).build();
    }

    @GET 
    @Path("/merchant/{id}")
    public Response listForMerchant(@PathParam("id") int id) {
        List<Policy> policies = policyDAO.forMerchant(id);

        return Response.ok(policies).build();
    }

    @DELETE 
    @Path("/{id}")
    public Response deletePolicy(@PathParam("id") int id) {

        if(!policyDAO.existsById(id)) 
            throw new NotFoundException("Policy Doesn't Exist");

        policyDAO.delete(id);
        MessageResponse m = MessageResponse.message("Policy Deleted Successfully");

        return Response.ok(m).build();
    }
}
