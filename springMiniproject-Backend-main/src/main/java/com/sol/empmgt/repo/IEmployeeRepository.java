package com.sol.empmgt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.sol.empmgt.model.Employee;

@Repository
public interface IEmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByEmpName(String empName);

    List<Employee> findByEmpDesignation(String empDesignation);

    List<Employee> findByEmpSalary(Double empSalary);

}