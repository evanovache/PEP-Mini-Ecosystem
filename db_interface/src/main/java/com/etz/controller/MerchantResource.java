package com.etz.controller;

import java.util.List;

import com.etz.dao.MerchantDAO;
import com.etz.dto.MessageResponse;
import com.etz.exception.AlreadyExistsException;
import com.etz.exception.NotFoundException;
import com.etz.model.Merchant;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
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
    public Response addMerchant(Merchant merchant) {
        if (merchantDAO.existsById(merchant.getFundgateId()))
            throw new AlreadyExistsException("Merchant already exists");

        merchantDAO.add(merchant);
        merchant = merchantDAO.getByFundgateId(merchant.getFundgateId());
        MessageResponse message = MessageResponse.merchant("Merchant Added Successfully", merchant);
        return Response.status(Response.Status.CREATED)
                       .entity(message)
                       .build();
    }

    @GET
    public Response ListAllMerchants() {
        List<Merchant> merchants = merchantDAO.listAll();
        
        return Response.status(Response.Status.OK)
                       .entity(merchants)
                       .build();
    }

    @GET 
    @Path("/{id}")
    public Response findMerchant (@PathParam("id") String id) {
        Merchant merchant = merchantDAO.getByFundgateId(id);
        return Response.status(Response.Status.OK)
                       .entity(merchant)
                       .build();
    }


    @DELETE 
    @Path("/{id}")
    public Response deleteMerchant(@PathParam("id") String id) {
        if (!merchantDAO.existsById(id))
            throw new NotFoundException("Merchant doesn't exist");

        merchantDAO.delete(id);
        MessageResponse message = MessageResponse.message("Merchant Deleted Successfully");

        return Response.status(Response.Status.OK)
                       .entity(message)
                       .build();
    }
}
