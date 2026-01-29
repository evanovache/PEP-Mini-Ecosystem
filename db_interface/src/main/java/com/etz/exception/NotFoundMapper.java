package com.etz.exception;

import com.etz.dto.ErrorResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NotFoundMapper 
        implements ExceptionMapper<NotFoundException> {
    
    @Override 
    public Response toResponse(NotFoundException e) {
        return Response.status(Response.Status.NOT_FOUND)
                       .entity(new ErrorResponse("e.getMessage()"))
                       .build();
    }
}
