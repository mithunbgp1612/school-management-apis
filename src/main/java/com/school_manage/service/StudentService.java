package com.school_manage.service;

import com.school_manage.dao.StudentDao;
import com.school_manage.dto.Result;
import com.school_manage.dto.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentDao studentDao;

    public Student addStudentData(Student student){
        return studentDao.addStudentData(student);
    }

    public Result addResultStudent(Result result){
        return studentDao.addResultStudent(result);
    }

    public List<Student> searchStudents(String name, String className, String rollNumber) {
        return studentDao.searchStudents(name, className, rollNumber);
    }

    public Student updateStudent(Long id, Student student) {
        return studentDao.updateStudent(id,student);
    }

    public Student getById(Long id){
        return studentDao.getById(id);
    }

    public String deleteStudentData(Long id){
        return studentDao.deleteStudentData(id);
    }
}
