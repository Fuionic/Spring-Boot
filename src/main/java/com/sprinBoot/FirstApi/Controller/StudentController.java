package com.sprinBoot.FirstApi.Controller;

import com.sprinBoot.FirstApi.Bean.Student;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("students")
public class StudentController {


    //http://localhost:8080/students
    @GetMapping
    public Student getStudent(){
        Student student = new Student(
                1,
                "John",
                "Doe"
        );

        return student;
    }

    //http://localhost:8080/students
    @GetMapping
    public List<Student> getStudents(){
        List<Student> students = new ArrayList<>();
        students.add(new Student (1, "John", "Doe"));
        students.add(new Student (2, "Jane", "Smith"));
        students.add(new Student (3, "Bob", "Johnson"));
        students.add(new Student (4, "Alice", "Williams"));
        students.add(new Student(5, "Charlie", "Brown"));

        return students;
    }

    //Springboot RestApi with PathVariable
    //{id} - URI template variable
    //http://localhost:8080/students/1
    @GetMapping("{id}")
    public Student studentsPathVariable(@PathVariable int id){
        Student student = new Student(
                id,
                "John",
                "Doe"
        );

        return student;
    }

    //Springboot RestApi with RequestParam
    //http://localhost:8080/students/query?id=1 & firstname=John & lastname=Doe
    @GetMapping("query")
    public Student studentsRequestParam(@RequestParam int id,
                                        @RequestParam String firstname,
                                        @RequestParam String lastname){

        Student student = new Student(
                id,
                firstname,
                lastname
        );

        return student;
    }

    //Spring boot Ret Api that handles Post Request
    //@PostMapping and @RequestBody
    //http://localhost:8080/students/create
    @PostMapping("create")
    public Student createStudent(@RequestBody Student student){
        System.out.println(student.getId());
        System.out.println(student.getFirstname());
        System.out.println(student.getLastname());

        return student;
    }

    //Spring boot Rest Api that handles Put Request
    //@PutMapping and @RequestBody
    //http://localhost:8080/students/update
    @PutMapping("update")
    @ResponseStatus(HttpStatus.OK)
    public Student updateStudent(@RequestBody Student student){
        System.out.println(student.getId());
        System.out.println(student.getFirstname());
        System.out.println(student.getLastname());

        return student;
    }

    //Spring boot Rest Api that handles Delete Request
    //@DeleteMapping and @RequestBody
    //http://localhost:8080/students/3/delete
    @DeleteMapping("{id}/delete")
    public String deleteStudent(@PathVariable int id){
        System.out.println(id);
        return "Student deleted successfully";
    }


}
