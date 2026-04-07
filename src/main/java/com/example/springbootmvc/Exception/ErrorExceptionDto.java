package com.example.springbootmvc.Exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ErrorExceptionDto(String message , String detailedMessage, LocalDateTime dateTime) {


}
