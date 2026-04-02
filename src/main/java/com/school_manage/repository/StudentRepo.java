package com.school_manage.repository;

import com.school_manage.dto.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student, Long> {
    boolean existsByRegNumber(String regNumber);

    @Query("""
        SELECT s FROM Student s
        WHERE (:name IS NULL OR LOWER(s.firstName) LIKE LOWER(CONCAT('%', :name, '%')))
          AND (:className IS NULL OR s.className = :className)
          AND (:rollNumber IS NULL OR s.rollNumber = :rollNumber)
    """)
    List<Student> searchStudents(
            @Param("name") String name,
            @Param("className") String className,
            @Param("rollNumber") String rollNumber
    );

    Optional<Student> findById(Long id);
    boolean existsByClassNameAndRollNumber(String className, Long rollNumber);


}
