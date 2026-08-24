package com.ship.p2.exceptions;

public class ApiException extends RuntimeException {

    // private final String error;
    private final int status;

    public ApiException(String message, int status) {
        super(message);
        // this.error = error;
        this.status = status;
    }

    // public String getError() {
    //     return error;
    // }

    public int getStatus() {
        return status;
    }
}
