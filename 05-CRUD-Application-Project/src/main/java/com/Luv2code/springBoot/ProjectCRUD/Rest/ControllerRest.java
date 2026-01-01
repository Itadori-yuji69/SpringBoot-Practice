package com.Luv2code.springBoot.ProjectCRUD.Rest;

import com.Luv2code.springBoot.ProjectCRUD.DAO.EmployeeDAO;

import com.Luv2code.springBoot.ProjectCRUD.entity.Employee;
import com.Luv2code.springBoot.ProjectCRUD.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;




@RestController
@RequestMapping("/Api")
public class ControllerRest {


    /// THIS IS DIRTY CODE WE WILL USE SERVICE

////    private EmployeeDAO employeeDAO;
//
//    public  ControllerRest(EmployeeDAO employeeDAO)
//    {
//        this.employeeDAO = employeeDAO;
//    }
//
//    @GetMapping("/Employee")
//     public List<Employee> findAll()
//    {
//        return  employeeDAO.findAll();
//    }


    private EmployeeService employeeService;

    @Autowired
    public  ControllerRest(EmployeeService employeeService)
    {
        this.employeeService = employeeService;
    }


    @GetMapping("/Employees")
    public  List<Employee> findAll()
    {
        return  employeeService.findAll();
    }

    @GetMapping("/Employees/{employeeId}")
    public  Employee findbyId(@PathVariable int employeeId)
    {
        Employee dbemployee =   employeeService.findbyId(employeeId);

        if(dbemployee == null)
        {
            throw  new RuntimeException("Employee id Not Found -" + employeeId);
        }

        return  dbemployee;
    }


    @PostMapping("/Employees")
    public  Employee save(@RequestBody Employee emp)
    {
        //just in case if they send id by mistake ;

        emp.setId(0);

        Employee savedemp = employeeService.save(emp);


        return  savedemp;
    }


    @PutMapping("/Employees")
    public Employee UpdateEmployee(@RequestBody Employee emp)
    {
        Employee UpdatedEMP = employeeService.save(emp);

        return  UpdatedEMP;
    }


    /// Delete Method

    @DeleteMapping("/Employees/{id}")
    public  void detleteEmployee(@PathVariable int id)
    {

        employeeService.deleteByid(id);


    }

}
