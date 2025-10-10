package org.example.mealsapp.controller.rs.base;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

public class ResponseImpl<T> extends BaseResponse<T> {
    public ResponseImpl() {
        super();
    }
    public ResponseEntity<ResponseImpl<T>> buildResponse(HttpStatus status) {
        return new ResponseEntity<>(this, status);
    }
}
