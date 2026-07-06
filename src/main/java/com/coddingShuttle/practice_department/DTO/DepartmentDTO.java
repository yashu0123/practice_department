package com.coddingShuttle.practice_department.DTO;

import lombok.NonNull;

import java.time.LocalDateTime;

public class DepartmentDTO {

    @NonNull
    private Long id;

    @NonNull
    private String title;

    @NonNull
    private Boolean isActive;

    @NonNull
    private LocalDateTime localDateTime;

}
