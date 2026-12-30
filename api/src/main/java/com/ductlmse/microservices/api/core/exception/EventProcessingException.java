package com.ductlmse.microservices.api.core.exception;

public class EventProcessingException extends RuntimeException {

    public EventProcessingException(String errMsg) {
        super(errMsg);
    }

}
