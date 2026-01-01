package com.springlearn.cruddemo;

import com.springlearn.cruddemo.DataAccessobject.StudentDao;
import com.springlearn.cruddemo.entity.student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.PrintStream;
import java.util.List;


@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDao studentDao)

	{
		return  runner -> {
//			createStudent(studentDao);

			createmultiplestudent(studentDao);

//			ReadDataFromTable(studentDao);

//			 queryForStudents(studentDao);

//			queryForStudentsbyLastName(studentDao);

//			 getupdateUser(studentDao);

//			getRemove(2, studentDao);

//			DeleteAll(studentDao);

		};
	}

	private void DeleteAll(StudentDao studentDao) {

		int ans = studentDao.deleteAll();

		System.out.println(ans);
	}

	private void getRemove(int i, StudentDao studentDao) {

		studentDao.remove(i);

	}


	private void getupdateUser(StudentDao studentDao) {

		int studentId=1;
		System.out.println("Getting studnet id is :"+studentId);
		student thestudent = studentDao.ReadStudent(studentId);

		//change the firstNaame to "scooby"

		System.out.println(thestudent.getFirstName());
		thestudent.setFirstName("manjan");

		//changed the firstname
		studentDao.update(thestudent);

		System.out.println(thestudent.getFirstName());


	}

	private void queryForStudentsbyLastName(StudentDao studentDao) {

		//get a list of students

		List<student> theStudents = studentDao.FindbyLastName("B");

		//display list of the students
		for(student tempstudent: theStudents)
		{
			System.out.println(tempstudent);
		}
	}

	private void ReadDataFromTable(StudentDao studentDao) {

		student tempStudent = studentDao.ReadStudent(2);

		System.out.println(tempStudent.getFirstName());
		System.out.println(tempStudent.getLastName());
		System.out.println(tempStudent.getEmail());



	}



	private void createmultiplestudent(StudentDao studentDao)
	{
		System.out.println("Creating multiple student Objects ...............");

		student tempstudent1 = new student("H","G","gunjancahuke05@gmail.com");
		student tempstudent2 = new student("J","I","gunjancahuke05@gmail.com");
		student tempstudent3 = new student("L","K","gunjancahuke05@gmail.com");

		studentDao.save(tempstudent1);
		studentDao.save(tempstudent2);
		studentDao.save(tempstudent3);

		System.out.println("saved  student, generateda Id	" + tempstudent1.getId());
		System.out.println("saved  student, generateda Id	" + tempstudent2.getId());
		System.out.println("saved  student, generateda Id	" + tempstudent3.getId());



	}
	private void createStudent(StudentDao studentDao) {

		//createstudentObject
		System.out.println("Craeting new student Object..........");
		student tempstudent = new student("gunajan","chauke","gunjancahuke05@gmail.com");


		System.out.println("Savinf the object");
		studentDao.save(tempstudent);

		System.out.println("saved  student, generateda Id	" + tempstudent.getId());


	}


	private  void  queryForStudents(StudentDao studentDao)
	{
		//get a list of students
		List<student> thestudents = studentDao.ReadAllStudents();

		//display list of students
		for(student tempstudent:thestudents)
		{
			System.out.println(tempstudent);
		}
	}

}
