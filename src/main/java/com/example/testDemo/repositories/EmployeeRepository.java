package com.example.testDemo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.testDemo.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByEmail(String email);
}
