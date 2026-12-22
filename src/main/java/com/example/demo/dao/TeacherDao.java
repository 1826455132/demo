package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Teacher;

public interface TeacherDao extends JpaRepository<Teacher,String>{

}
