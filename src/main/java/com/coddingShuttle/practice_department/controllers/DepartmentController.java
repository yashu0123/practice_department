package com.coddingShuttle.practice_department.controllers;


import com.coddingShuttle.practice_department.DTO.DepartmentDTO;
import com.coddingShuttle.practice_department.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    private final DepartmentService departmentService;

    DepartmentController(DepartmentService departmentService)
    {
        this.departmentService = departmentService;
    }

    @GetMapping(path = "/departments")
    public ResponseEntity<List<DepartmentDTO>>getAllDepartment()
    {
        return ResponseEntity.ok(departmentService.getAllDepartment());
    }

    @PostMapping(path="/departments")
    public ResponseEntity<DepartmentDTO>createDepartment(@RequestBody @Valid DepartmentDTO departmentDTO)
    {
        DepartmentDTO department = departmentService.createDepartment(departmentDTO);

        return new ResponseEntity<>(department, HttpStatus.CREATED);
    }
    @GetMapping(path="/departments/{id}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long id)
    {
        DepartmentDTO department = departmentService.getDepartmentById(id);

        return ResponseEntity.ok(department);
    }
    @DeleteMapping(path = "/departments/{id}")
    public Boolean deleteDepartmentById(@PathVariable Long id)
    {
        Boolean isDeleted = departmentService.deleteDepartmentById(id);
        return isDeleted;
    }
    @PutMapping(path = "/departments/{id}")
    public ResponseEntity<DepartmentDTO>updateDepartemtnById(@RequestBody DepartmentDTO departmentDTO, @PathVariable Long id)
    {
        DepartmentDTO departmentDTO1 = departmentService.updateDepartemtnById(departmentDTO,id);

        return new ResponseEntity<>(departmentDTO1 , HttpStatus.OK);
    }


}
