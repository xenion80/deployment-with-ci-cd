package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.repositories;
import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.entities.Employee;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;

import java.util.List;

public interface EmployeeRepository extends JpaRepositoryImplementation<Employee, Long> {
    List<Employee> findByEmail(String email);
}