package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Term;

public interface TermDao extends JpaRepository<Term,String>{

}