package com.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Student;

//@Repository 
public interface StudentReository extends JpaRepository<Student, Long> {

}
