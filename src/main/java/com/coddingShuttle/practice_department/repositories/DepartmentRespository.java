package com.coddingShuttle.practice_department.repositories;

import com.coddingShuttle.practice_department.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRespository extends JpaRepository<DepartmentEntity, Long> {
}
