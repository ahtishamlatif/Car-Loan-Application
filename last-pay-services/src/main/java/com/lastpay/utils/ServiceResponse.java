package com.lastpay.utils;

import org.springframework.http.HttpStatus;

public class ServiceResponse<T>  {

    private int statusCode;    // ← numeric HTTP status
    private boolean success;
    private T data;
    private String message;

    // Constructors
    public ServiceResponse() {}

    public ServiceResponse(HttpStatus httpStatus, boolean success, T data, String message) {
        this.statusCode = httpStatus.value();   // numeric code
        this.success = success;
        this.data = data;
        this.message = message;
    }

    // Success helper
    public static <T> ServiceResponse<T> success(T data) {
        return new ServiceResponse<>(HttpStatus.OK, true, data, "Operation completed successfully");
    }

    // Error helper
    public static <T> ServiceResponse<T> error(String message, HttpStatus status) {
        return new ServiceResponse<>(status, false, null, message);
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
