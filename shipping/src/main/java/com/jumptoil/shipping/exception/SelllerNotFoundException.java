
package com.jumptoil.shipping.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)  // This ensures Spring returns 404
public class SelllerNotFoundException extends RuntimeException {
    public SelllerNotFoundException(String message) {
        super(message);
    }
}