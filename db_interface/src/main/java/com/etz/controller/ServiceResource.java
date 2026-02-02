package com.etz.controller;

import java.util.List;

import com.etz.dao.ServiceDAO;
import com.etz.dto.MessageResponse;
import com.etz.exception.AlreadyExistsException;
import com.etz.exception.NotFoundException;
import com.etz.model.Service;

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

@Path("/services")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ServiceResource {
    
    @Inject 
    private ServiceDAO serviceDAO;

    @POST 
    public Response addService(Service service) {
        if (serviceDAO.exists(service.getServiceCode()))
            throw new AlreadyExistsException("Service Already Exists");

        serviceDAO.add(service);
        service = serviceDAO.getByCode(service.getServiceCode());
        MessageResponse message = MessageResponse.service("Service Added Successfully", service);
        return Response.status(Response.Status.CREATED)
                       .entity(message)
                       .build();
    }

    
    @GET 
    public Response listAllServices() {
        List<Service> services = serviceDAO.listAll();

        return Response.status(Response.Status.OK)
                       .entity(services)
                       .build();
    }

    @GET 
    @Path("/{code}")
    public Response findService(@PathParam("code") String code) {
        Service service = serviceDAO.getByCode(code);

        return Response.status(Response.Status.OK)
                       .entity(service)
                       .build();
    }

    @GET 
    @Path("/merchant/{id}")
    public Response getServiceForMerchant(@PathParam("id") int id) {
        List<Service> services = serviceDAO.forMerchant(id);

        return Response.status(Response.Status.OK)
                       .entity(services) 
                       .build();
        
    }

    @DELETE
    @Path("/{code}")
    public Response delete(@PathParam("code") String code) {
        if (!serviceDAO.exists(code))
            throw new NotFoundException("Service doesn't exist");

        serviceDAO.delete(code);
        MessageResponse message = MessageResponse.message("Service deleted successfully");
        return Response.status(Response.Status.OK)
                       .entity(message)
                       .build();
    }
}
