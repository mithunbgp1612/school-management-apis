package com.school_manage.repository;

import com.school_manage.dto.Result;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentResultRepo extends JpaRepository<Result, Long> {
}
