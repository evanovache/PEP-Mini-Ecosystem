package com.etz.fundgate.exception;

import com.etz.resource.MessageResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


@Provider
public class APICallMapper 
    implements ExceptionMapper<APICallException> {

    @Override
    public Response toResponse(APICallException e) {
        return Response.status(Response.Status.FORBIDDEN)
                       .entity(new MessageResponse(e.getMessage()))
                       .build();
    }
    
}
