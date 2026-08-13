package com.example.StudentCRUD.controller;

import com.example.StudentCRUD.model.Student;
import com.example.StudentCRUD.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

        @GetMapping("students")
        public List<Student> getStudents(){
            return studentService.getStudents();
        }

        @GetMapping("students/{rollno}")
        public Student getStudentByRollno(@PathVariable("rollno") int rollno){
            return studentService.getstudentbyid(rollno);
        }

        @PostMapping("students")
        public String addStudent(@RequestBody Student student){
             studentService.addstudent(student);
             return "post mapping success";

        }
        @PutMapping("students")
        public String updateStudent(@RequestBody Student student){
           return studentService.updateStudent(student);
        }
        @PatchMapping("students/{rollno}")
        public String changeField(@PathVariable ("rollno") int rollno, @RequestBody Student student){
            return studentService.changeField(rollno,student);
        }
        @DeleteMapping("students/{rollno}")
        public String deleteStudent(@PathVariable("rollno") int rollno){
            return studentService.deleteStudent(rollno);
        }
}
