package com.school_manage.controller;

import com.school_manage.dto.Result;
import com.school_manage.dto.Student;
import com.school_manage.dto.StudentDataObject;
import com.school_manage.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/school/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<StudentDataObject> addStudentData(@Valid @RequestBody Student student){
        Student savedStudent = studentService.addStudentData(student);
        String myMessage="Student data saved successfully..";
        StudentDataObject response = new StudentDataObject(myMessage, savedStudent);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PostMapping("/addResults")
    public ResponseEntity<Result> addResultStudent(@RequestBody Result result){
        return ResponseEntity.ok(studentService.addResultStudent(result));
    }

    // serch data by name,class name,roll number and show all all student list
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String className,
            @RequestParam(required = false) String rollNumber) {

        return ResponseEntity.ok(
                studentService.searchStudents(name, className, rollNumber)
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {

        Student updatedStudent = studentService.updateStudent(id, student);
        return ResponseEntity.ok(updatedStudent);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        Student getByStudentId=studentService.getById(id);
        return ResponseEntity.ok(getByStudentId);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.deleteStudentData(id));
    }
}
