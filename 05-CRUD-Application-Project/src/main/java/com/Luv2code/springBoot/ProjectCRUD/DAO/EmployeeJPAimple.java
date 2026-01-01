package com.Luv2code.springBoot.ProjectCRUD.DAO;

import com.Luv2code.springBoot.ProjectCRUD.entity.Employee;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeJPAimple implements  EmployeeDAO {


   //    define the field for entity manager
    private EntityManager entityManager;

     @Autowired
     EmployeeJPAimple(EntityManager entityManager)
     {
         this.entityManager = entityManager;
     }


    // setUp constructor Injection
    @Override
    public List<Employee> findAll() {

     // create the query
        TypedQuery<Employee> theQuery =  entityManager.createQuery("from Employee", Employee.class);

    // execute and return the lsit
        List<Employee> thelist = theQuery.getResultList();


    //return the list
         return  thelist;
    }

    @Override
    public Employee findbyId(int id) {

         Employee theemoloyee = entityManager.find(Employee.class, id);


         return  theemoloyee;
    }

    @Override
    public Employee save(Employee employee) {

         Employee dbemployee = entityManager.merge(employee);

         return  dbemployee;
    }

    @Override
    public void deleteByid(int id) {

         Employee dbemployee = entityManager.find(Employee.class, id);

         entityManager.remove(dbemployee);


    }

}

























