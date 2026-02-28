package com.avni.springbootwebtutorial.repositories;

import com.avni.springbootwebtutorial.entities.EmployeeEntity;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

}
