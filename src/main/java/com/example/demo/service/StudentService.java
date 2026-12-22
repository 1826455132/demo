package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.entity.Student;

public interface StudentService {
	public List<Student> queryAllStaffList();
	public Page<Student> pageList();
}