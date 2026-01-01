package com.springlearn.cruddemo.DataAccessobject;

import com.springlearn.cruddemo.entity.student;

import java.util.List;

public interface StudentDao {

    void save(student thestudent);

    student ReadStudent(int id);

     List<student> ReadAllStudents();

     List<student> FindbyLastName(String lastname);

     void update(student thestudent);

     void remove(int i);

     int  deleteAll();
}
