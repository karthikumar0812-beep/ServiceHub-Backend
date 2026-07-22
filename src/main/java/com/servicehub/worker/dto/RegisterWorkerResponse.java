package com.servicehub.worker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RegisterWorkerResponse {

    private Long workerId;
    private String message;
}