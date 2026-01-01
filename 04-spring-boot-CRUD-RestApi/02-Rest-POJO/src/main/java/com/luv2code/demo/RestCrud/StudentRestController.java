package com.luv2code.demo.RestCrud;


import com.luv2code.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/Api")
public class StudentRestController {

    List<Student> TheStudents = new ArrayList<>();


    // To Load the Data Student Data Only Once ==

    @PostConstruct
    public  void LoadData()
    {


        TheStudents.add(new Student("ANhi", "Jailswak"));
        TheStudents.add(new Student("uuafd", "auuaid"));
        TheStudents.add(new Student("ainfbh", "uieif"));

    }

    @GetMapping("/Students")
    public List<Student> getStudents()
    {

        return TheStudents;
    }

    @GetMapping("/Students/{studentId}")
    public  Student getStudentid(@PathVariable int studentId)
    {

        if((studentId >= TheStudents.size()) || studentId < 0) {
            throw new StudentNotFoundException("Student id Not found - " + studentId);
        }

        return  TheStudents.get(studentId);

    }


    // Add an eception Handler  using  @ExceptionHandler

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException excp)
    {
        // create StudentErrorResponse

        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(excp.getMessage());
        error.setTimestamp(System.currentTimeMillis());

        return  new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

}
