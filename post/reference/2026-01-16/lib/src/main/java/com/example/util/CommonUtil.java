package com.example.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class CommonUtil {

    public static ResponseEntity<String> createResponse(String msg) {
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
}
