package org.example.mealsapp.controller.rs.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseRequest {
    private String requestId = java.util.UUID.randomUUID().toString();
    private long timestamp = System.currentTimeMillis();
}
