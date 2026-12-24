package com.example.dto;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime errorTime , String errorMessage) {

}
