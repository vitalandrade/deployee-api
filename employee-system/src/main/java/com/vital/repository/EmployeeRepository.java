package com.vital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vital.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
