package com.example.demo.service.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.example.demo.dao.StudentDao;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	private StudentDao studentDao;

	@Override
	public List<Student> queryAllStaffList() {
		Iterable<Student> iterable = studentDao.findAll();
		List<Student> list = new ArrayList<Student>();
		Iterator<Student> iterator = iterable.iterator();
		while (iterator.hasNext()) {
			Student next = iterator.next();
			list.add(next);
		}
		return list;
	}

	@Override
	public Page<Student> pageList() {
		PageRequest p = PageRequest.of(0, 5);//第一页前五个数据
		Page<Student> pageList = null;
		int total = studentDao.findAll().size();
		if(total >0) {
			pageList = studentDao.findAll(p);
		}
		// TODO Auto-generated method stub
		return pageList;
	}
	
}