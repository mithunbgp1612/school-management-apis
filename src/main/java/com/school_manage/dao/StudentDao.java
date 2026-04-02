package com.school_manage.dao;

import com.school_manage.dto.Result;
import com.school_manage.dto.Student;
import com.school_manage.repository.StudentRepo;
import com.school_manage.repository.StudentResultRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StudentDao {

    @Autowired
    StudentRepo studentRepo;
    @Autowired
    StudentResultRepo resultRepo;

    public Student addStudentData(Student student){
        if(studentRepo.existsByRegNumber(student.getRegNumber())){
            throw new RuntimeException("Admission number already exists");
        }
        if(studentRepo.existsByClassNameAndRollNumber(
                student.getClassName(),
                student.getRollNumber())){
            throw new RuntimeException("This roll number already exists in this class");
        }
        return studentRepo.save(student);
    }



    public Result addResultStudent(Result result){
        if(studentRepo.existsByRegNumber((result.getStudent().getRegNumber()))){
            throw new RuntimeException("Result update..");
        }
        return resultRepo.save(result);
    }

    public List<Student> searchStudents(String name, String className, String rollNumber) {
        List<Student> list = studentRepo.searchStudents(name, className, rollNumber);
        if (list.isEmpty()) {
            throw new RuntimeException("Student data not found.");
        }
        return list;
    }

    public Student updateStudent(Long id, Student student) {
        Student existingStudent = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existingStudent.setRegNumber(student.getRegNumber());
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setGender(student.getGender());
        existingStudent.setDateOfBirth(student.getDateOfBirth());
        existingStudent.setAdmissionDate(student.getAdmissionDate());
        existingStudent.setClassName(student.getClassName());
        existingStudent.setRollNumber(student.getRollNumber());
        existingStudent.setSection(student.getSection());
        existingStudent.setSession(student.getSession());
        existingStudent.setFatherName(student.getFatherName());
        existingStudent.setMotherName(student.getMotherName());
        existingStudent.setParentMobile(student.getParentMobile());
        existingStudent.setParentEmail(student.getParentEmail());
        existingStudent.setAddress(student.getAddress());
        existingStudent.setCity(student.getCity());
        existingStudent.setState(student.getState());
        existingStudent.setPincode(student.getPincode());

        return studentRepo.save(existingStudent);
    }
    public Student getById(Long id){
        return studentRepo
                .findById(id)
                .orElseThrow(()->new RuntimeException("Student id not found: "+id));
    }
    public String deleteStudentData(Long id){
        Student student=studentRepo.findById(id).orElseThrow(()->new RuntimeException("Student id not found."+id));
         studentRepo.delete(student);
         return "Student data delete successfully.";
    }

}
