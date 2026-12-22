package com.example.demo.entity;

import java.util.ArrayList;

import com.example.demo.entity.Teacher;

public class ResponsiblePerson extends Teacher{
	public ResponsiblePerson(String id,String tno, String name) {
		super(id,tno, name);
		addTeacher(this);
		// TODO Auto-generated constructor stub
	}
	private ArrayList<Teacher> list=new ArrayList<Teacher>();
	public void addTeacher(Teacher teacher) {
		list.add(teacher);
	}
	public void removeTeacher(Teacher teacher) {
		for(int i=0;i<list.size();i++) {
			if(list.get(i).getTno().equals(teacher.getTno())) {
				list.remove(i);
			}
		}
	}
}
