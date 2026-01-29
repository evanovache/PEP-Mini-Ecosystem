package com.etz.exception;

import com.etz.dto.ErrorResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


@Provider
public class AlreadyExistsMapper 
        implements ExceptionMapper<AlreadyExistsException> {
    
    @Override 
    public Response toResponse(AlreadyExistsException e) {
        return Response.status(Response.Status.CONFLICT) 
                       .entity(new ErrorResponse(e.getMessage())) 
                       .build();
    }
}
