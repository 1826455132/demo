package com.example.demo.dao;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.example.demo.entity.DataClass;
import com.example.demo.entity.Student;
import com.example.demo.entity.Teacher;
import com.example.demo.entity.Team;
import com.example.demo.entity.TeamDetail;
import com.example.demo.entity.Term;
import com.example.demo.entity.Topic;
import com.example.demo.entity.User;

@RunWith(SpringRunner.class)
@SpringBootTest
public class DaoTest {
	@Autowired
	private StudentDao studentDao;
	
	@Autowired
	private TermDao termDao;
	
	@Autowired
	private TeamDetailDao teamDetailDao;
	
	@Autowired
	private TeacherDao teacherDao;
	
	@Autowired
	private TeamDao teamDao;
	
	@Autowired
	private UserDao userDao;
	
	@Autowired
	private TopicDao topicDao;
	
	@Autowired
	private ClassDao classDao;
	
	@Test
	public void test() {
		studentDao.save(new Student("1001", "18020101", "张三"));
		studentDao.save(new Student("1002", "18020102", "李四"));
		termDao.save(new Term("1", "2019-2020", 1));
		teacherDao.save(new Teacher("101","80081","李四"));
		teamDao.save(new Team("1","自由向前冲"));
		teamDetailDao.save(new TeamDetail("1","1001","1002"));
		userDao.save(new User("1001","123456",1));
		userDao.save(new User("1002","123456",1));
		userDao.save(new User("101","123456",2));
		topicDao.save(new Topic("1","制作程序设计平台","E:\\桌面\\各种课\\软件设计与体系结构\\软件设计与体系结构大作业说明-s.pdf"));
		classDao.save(new DataClass("1","180201", "18020101", "张三"));
		classDao.save(new DataClass("2","180201", "18020102", "张三"));
	}
	
}
