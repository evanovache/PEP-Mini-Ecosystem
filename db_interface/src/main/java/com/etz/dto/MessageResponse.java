package com.etz.dto;

import com.etz.model.Merchant;
import com.etz.model.Policy;
import com.etz.model.Service;

public class MessageResponse {
    private String message;
    private Merchant merchant;
    private Service service;
    private Policy policy;

    public MessageResponse() {}

    private MessageResponse(String message, Merchant merchant,
                        Service service, Policy policy) {
        this.message = message;
        this.merchant = merchant;
        this.service = service;
        this.policy = policy;
    }

    public static MessageResponse merchant(String message,
                                                 Merchant merchant)  {
        return new MessageResponse(message, merchant, null, null);
    } 

    public static MessageResponse message(String message) {
        return new MessageResponse(message, null, null, null);
    }

    public static MessageResponse service(String message,
                                          Service service) {
        return new MessageResponse(message, null, service, null);
    }

    public static MessageResponse policy(String message, 
                                          Policy policy) {
        return new MessageResponse(message, null, null, policy);
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public Policy getPolicy() {
        return policy;
    }

    public void setPolicy(Policy policy) {
        this.policy = policy;
    }
}
