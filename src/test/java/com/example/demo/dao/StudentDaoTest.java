package com.example.demo.dao;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.example.demo.entity.Student;

@RunWith(SpringRunner.class)
@SpringBootTest
public class StudentDaoTest {
	@Autowired
	StudentDao studentDao;
	@Test
	public void test() {
//		Student s = new Student();
//		s.setSno("1001");
//		s.setName("lijao");
//		studentDao.save(s);
//		studentDao.save(new Student("192016", "yanzhi"));
		Iterable<Student> iterable = studentDao.findAll();
		  List<Student> list=new ArrayList<Student>();
		  Iterator<Student> iterator = iterable.iterator();
		  while(iterator.hasNext()){
		   Student next = iterator.next();
		   list.add(next);
		   System.out.println(next.getSno()+" "+next.getName());
		  }
		  System.out.println(list.size());
//		
	}
}
