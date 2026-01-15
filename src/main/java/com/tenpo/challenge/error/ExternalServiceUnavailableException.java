package com.tenpo.challenge.error;

public class ExternalServiceUnavailableException extends RuntimeException {
    public ExternalServiceUnavailableException(String msg, Throwable cause) { super(msg, cause); }
}
