package com.springlearn.cruddemo.DataAccessobject;

import com.springlearn.cruddemo.entity.student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Repository
public class StudentDaoimp implements  StudentDao{

    //define field for entity manager
    private EntityManager entityManager;


    //inject entity manager using constructor injection

    @Autowired
    public  StudentDaoimp(EntityManager entityManager){
        this.entityManager=entityManager;
    }

    //implement save manager
    @Override
    @Transactional
    public void save(student thestudent) {
       entityManager.persist(thestudent);  ///IT WILL THE OBJECT TO TAHe TABLE
    }


    @Override
    @Transactional
   public student ReadStudent(int id)
    {
        student tempStudent = entityManager.find(student.class,id);

        return  tempStudent;
    }

    @Override
    public List<student> ReadAllStudents() {

        //create query
        TypedQuery<student> theQuery = entityManager.createQuery("FROM student ", student.class);

        return theQuery.getResultList();
    }

    @Override
    public List<student> FindbyLastName(String lastname) {

        //create query
        TypedQuery<student> theQuery = entityManager.createQuery("FROM student WHERE lastName=: theData", student.class);

        //set the query parameters
        theQuery.setParameter("theData", lastname);

        return theQuery.getResultList();
    }

    @Override
    @Transactional
    public void update(student thestudent) {

        entityManager.merge(thestudent);
    }

    @Override
    @Transactional
    public void remove(int i) {

        //find the student

        student temp = entityManager.find(student.class,i);

        //remove the student;

        entityManager.remove(temp);

    }

    @Override
    @Transactional
    public int  deleteAll() {

        int numberOfdeletes = entityManager.createQuery("DELETE  FROM student").executeUpdate();

        return numberOfdeletes;
    }


}
