package com.example.StudentCRUD.service;

import com.example.StudentCRUD.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    List<Student> students = new ArrayList<>(
            Arrays.asList(
                    new Student(1, "bharathi", "AI"),
                    new Student(2, "arun", "java backend")
            )
    );

    public List<Student> getStudents() {
        return students;
    }

    public Student getstudentbyid(int rollno) {
        int index = 0;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollno() == rollno) {
                index = i;
            }
        }
        return students.get(index);
    }

    public void addstudent(Student student) {
        students.add(student);


    }

    public String updateStudent(Student student) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollno() == student.getRollno()) {
                index = i;
                found = true;
            }
        }
        if (found == false) {
            return "no such student exist";

        } else {
            students.set(index, student);
            return "update success";
        }
    }

    public String deleteStudent(int rollno) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollno() == rollno) {
                index = i;
                found = true;
                break;
            }
        }

        if (found == true) {
            students.remove(index);
            return "delete success";
        } else {
            return "no such student exists";
        }

    }

    public String changeField(int rollno, Student student) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollno() == rollno) {
                index = i;
                found = true;
                break;

            }
        }
        if (found == false) {
            return "no such students exits";
        }
        if (student.getName() != null) {
            students.get(index).setName(student.getName());
        }
        if (student.getTechnology() != null) {
            students.get(index).setTechnology(student.getTechnology());
        }
        return "field is changed successfully";
    }
}
