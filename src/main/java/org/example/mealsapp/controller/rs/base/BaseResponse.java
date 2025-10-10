package org.example.mealsapp.controller.rs.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseResponse<T> {
    private T payload;

    public static <T> ResponseEntity<BaseResponse<T>> buildResponse(T payload, HttpStatus status) {
        BaseResponse<T> response = new BaseResponse<>(payload);
        return new ResponseEntity<>(response, status);
    }
}
