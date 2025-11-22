package com.project.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.entity.Student;
import com.project.repository.StudentReository;
import com.project.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentReository studRepo;
	
	public StudentServiceImpl(StudentReository studRepo) {
		super();
		this.studRepo = studRepo;
	}

	@Override
	public List<Student> getAllStudent() {
		return studRepo.findAll();
	}

}
