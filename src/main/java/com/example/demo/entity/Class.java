package com.example.demo.entity;

import java.util.ArrayList;

public class Class {
	private String no;
	
	private ArrayList<Student> studentList=new ArrayList<Student>();
	private String responseTeacher;
	public ArrayList<Student> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<Student> studentList) {
		this.studentList = studentList;
	}
	public void addStudent(Student student) {
		studentList.add(student);
	}
	public void removeStudent(Student student) {
		for(int i=0;i<studentList.size();i++) {
			if(studentList.get(i).getSno().equals(student.getSno())) {
				studentList.remove(i);
			}
		}
	}

	public String getResponseTeacher() {
		return responseTeacher;
	}

	public void setResponseTeacher(String responseTeacher) {
		this.responseTeacher = responseTeacher;
	}

	public String getNo() {
		return no;
	}

	public void setNo(String no) {
		this.no = no;
	}
}
