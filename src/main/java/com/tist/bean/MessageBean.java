package com.tist.bean;

import lombok.Data;

@Data
public class MessageBean {
    private String message;
    private boolean success = Boolean.FALSE;

    public MessageBean(String message) {
        this.message = message;
    }

    public MessageBean(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
