package com.Luv2code.springBoot.ProjectCRUD.service;


import com.Luv2code.springBoot.ProjectCRUD.DAO.EmployeeDAO;
import com.Luv2code.springBoot.ProjectCRUD.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {


    private EmployeeDAO employeeDAO;


    @Autowired
    public  EmployeeServiceImpl(EmployeeDAO employeeDAO)
    {
        this.employeeDAO = employeeDAO;
    }

    @Transactional
    @Override
    public List<Employee> findAll() {
        return employeeDAO.findAll();
    }

    @Transactional
    @Override
    public Employee findbyId(int id) {
        return employeeDAO.findbyId(id);
    }

    @Transactional
    @Override
    public Employee save(Employee employee) {
        return employeeDAO.save(employee);
    }

    @Transactional
    @Override
    public void deleteByid(int id) {

          employeeDAO.deleteByid(id);

    }
}
