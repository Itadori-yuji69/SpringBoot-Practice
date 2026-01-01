package com.Luv2code.springBoot.ProjectCRUD.DAO;

import com.Luv2code.springBoot.ProjectCRUD.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    //that's It ... No need to write any code LOL }|||||
}
