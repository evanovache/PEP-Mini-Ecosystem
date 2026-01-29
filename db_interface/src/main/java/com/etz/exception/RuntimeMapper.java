package com.etz.exception;

import com.etz.dto.ErrorResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RuntimeMapper 
        implements ExceptionMapper<RuntimeException> {
    
    @Override 
    public Response toResponse(RuntimeException e) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                       .entity(new ErrorResponse(e.getMessage()))
                       .build();
    }
}
