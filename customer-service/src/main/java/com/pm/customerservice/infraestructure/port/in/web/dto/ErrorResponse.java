package com.pm.customerservice.infraestructure.port.in.web.dto;


import java.time.Instant;
import java.util.Map;

public record ErrorResponse(
        int statusCode,
        Map<String, String> errors,
        String path,
        Instant timeStamp
) {
}
