package com.example.hospital.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponseError {

    private int status;
    private String message;
}
