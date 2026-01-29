package com.etz.controller;

import java.util.List;

import com.etz.dao.MerchantDAO;
import com.etz.exception.AlreadyExistsException;
import com.etz.model.Merchant;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/merchants")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class MerchantResource {
    
    @Inject 
    private MerchantDAO merchantDAO;

    @POST
    @Path("/add")
    public Response addMerchant(Merchant merchant) {
        if (merchantDAO.existsById(merchant.getFundgateId()))
            throw new AlreadyExistsException("Merchant already exists");

        merchantDAO.add(merchant);
        Merchant m = merchantDAO.getByFundgateId(merchant.getFundgateId());

        return Response.status(Response.Status.CREATED)
                       .entity(m)
                       .build();
    }

    @GET
    public Response ListAllMerchants() {
        List<Merchant> merchants = merchantDAO.listAll();

        return Response.status(Response.Status.OK)
                       .entity(merchants)
                       .build();
    }
}
