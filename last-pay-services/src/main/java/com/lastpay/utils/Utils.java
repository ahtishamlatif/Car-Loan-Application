package com.lastpay.utils;

import org.springframework.http.HttpStatus;

public class Utils {
    /**
     * Converts a numeric HTTP status code to HttpStatus.
     * Falls back to INTERNAL_SERVER_ERROR if the code is invalid.
     *
     * @param statusCode numeric HTTP status code
     * @return HttpStatus object
     */
    public static HttpStatus resolveOrFallback(int statusCode) {
        HttpStatus status = HttpStatus.resolve(statusCode);
        return (status != null) ? status : HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
