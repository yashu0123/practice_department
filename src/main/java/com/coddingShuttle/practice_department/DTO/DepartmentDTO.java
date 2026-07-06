package com.coddingShuttle.practice_department.DTO;

import com.coddingShuttle.practice_department.annotations.PasswordValidation;
import com.coddingShuttle.practice_department.annotations.PrimeNumberValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
public class DepartmentDTO {


    private Long id;

    @NotNull(message = "Title cannot be empty")
    @JsonProperty("title")
    private String title;

    @AssertTrue
    private Boolean isActive;

    @PastOrPresent
    private LocalDate localDate;

    @NotNull()
    @PrimeNumberValidation(message = "Please Enter a prime number")
    private Integer primeNumber;

    @NotNull(message = "password cannot be empty")
    @PasswordValidation(message = "password must have at least one uppercase, lowercase, special character and length greater than 10")
    private String password;

}
