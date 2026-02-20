package com.productmanagementsystem.productmanagementsystem.Exception;

public class ApiException extends RuntimeException{
    String message;

    public ApiException(String message) {
        this.message = message;
    }
}
