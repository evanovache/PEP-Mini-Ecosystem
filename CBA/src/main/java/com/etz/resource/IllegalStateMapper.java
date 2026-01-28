package com.etz.resource;

import com.etz.dto.ErrorResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


@Provider
public class IllegalStateMapper 
    implements ExceptionMapper<IllegalStateException> {

    @Override 
    public Response toResponse(IllegalStateException e) {
        return Response.status(Response.Status.FORBIDDEN) // Should be OK
                       .entity(new ErrorResponse(e.getMessage()))
                       .build();
    }
}
