package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Topic;

public interface TopicDao extends JpaRepository<Topic,String>{

}
