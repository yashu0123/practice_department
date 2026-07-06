package com.coddingShuttle.practice_department.services;

import com.coddingShuttle.practice_department.DTO.DepartmentDTO;
import com.coddingShuttle.practice_department.entities.DepartmentEntity;
import com.coddingShuttle.practice_department.exceptions.ResourceNotFoundException;
import com.coddingShuttle.practice_department.repositories.DepartmentRespository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final DepartmentRespository departmentRespository;
    private final ModelMapper modelMapper;

    public DepartmentService(DepartmentRespository departmentRespository, ModelMapper modelMapper) {
        this.departmentRespository = departmentRespository;
        this.modelMapper = modelMapper;
    }

    public List<DepartmentDTO> getAllDepartment() {
        List<DepartmentEntity> departmentEntities = departmentRespository.findAll();
        List<DepartmentDTO> departmentDTOList =
                departmentEntities
                        .stream()
                        .map((department)->modelMapper.map(department , DepartmentDTO.class))
                        .collect(Collectors.toList());
        return departmentDTOList;


    }

    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        DepartmentEntity entity = modelMapper.map(departmentDTO , DepartmentEntity.class);

        DepartmentEntity entity1 = departmentRespository.save(entity);

        return modelMapper.map(entity1, DepartmentDTO.class);

    }

    public DepartmentDTO getDepartmentById(Long id) {

        DepartmentEntity entity = departmentRespository.findById(id).orElseThrow(()->new ResourceNotFoundException("department Not found with id :" + id));
        return modelMapper.map(entity , DepartmentDTO.class);
    }
    public Boolean isDepartmentExist(Long id){

        Boolean isExist = departmentRespository.existsById(id);
        return isExist;
    }


    public Boolean deleteDepartmentById(Long id) {

        Boolean isExist = isDepartmentExist(id);
        if(isExist==null) return false;
        departmentRespository.deleteById(id);
        return true;
    }

    public DepartmentDTO updateDepartemtnById(DepartmentDTO departmentDTO, Long id) {

        boolean isExist = isDepartmentExist(id);
        if(!isExist) throw new RuntimeException("Employee Id not found :"+ id);
        DepartmentEntity entity = modelMapper.map(departmentDTO , DepartmentEntity.class);
        entity.setId(id);
        departmentRespository.save(entity);
        return modelMapper.map(entity, DepartmentDTO.class);
    }
}
