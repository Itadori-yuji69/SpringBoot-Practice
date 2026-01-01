package com.Luv2code.springBoot.ProjectCRUD.service;

import com.Luv2code.springBoot.ProjectCRUD.entity.Employee;

import java.util.List;

public interface EmployeeService {

     List<Employee> findAll();

     Employee findbyId(int id);

     Employee save(Employee employee);

     void deleteByid(int id);

}
