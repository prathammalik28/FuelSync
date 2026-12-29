package com.example.dto.common;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime errorTime , String errorMessage) {

}
