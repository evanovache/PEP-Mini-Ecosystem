package com.etz.dto;

import com.etz.model.Merchant;

public class MessageResponse {
    private String message;
    private Merchant merchant;

    public MessageResponse() {}

    private MessageResponse(String message, Merchant merchant) {
        this.message = message;
        this.merchant = merchant;
    }

    public static MessageResponse merchant(String message,
                                                 Merchant merchant)  {
        return new MessageResponse(message, merchant);
    } 

    public static MessageResponse message(String message) {
        return new MessageResponse(message, null);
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
}
