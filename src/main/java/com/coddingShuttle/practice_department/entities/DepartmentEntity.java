package com.coddingShuttle.practice_department.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Setter;

import javax.annotation.processing.Generated;
import javax.lang.model.type.UnionType;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String title;

    private Boolean isActive;

    private LocalDate localDate;

}
