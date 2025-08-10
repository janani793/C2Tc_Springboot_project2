package com.tnsif.studentservice.repository;

import com.tnsif.studentservice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repository extends JpaRepository<Student, Long> {
   
}

