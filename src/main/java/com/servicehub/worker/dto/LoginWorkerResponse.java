package com.servicehub.worker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginWorkerResponse {

    private String token;
    private String message;
}