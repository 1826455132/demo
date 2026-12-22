package com.example.demo.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Team;

public interface TeamDao extends JpaRepository<Team,String>{

}
