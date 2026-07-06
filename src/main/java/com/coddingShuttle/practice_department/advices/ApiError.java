package com.coddingShuttle.practice_department.advices;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Data
@Builder
public class ApiError {

    private String message;

    private HttpStatus httpStatus;

    private List<String> suberror;
}
