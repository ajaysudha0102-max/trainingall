package com.ey.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.ey.entity.Student;
 
public interface StudentRepository extends JpaRepository <Student,Long> {
 
}