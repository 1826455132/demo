package com.example.demo.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/**
 * @author YJW
 *
 */
@Data
@Entity
@Table(name="class")
public class DataClass {

	@Id
	@Column(name="id")
	private String id;
	
	public String getClassId() {
		return classId;
	}

	public void setClassId(String classId) {
		this.classId = classId;
	}

	@Column(name="class_id")
	private String classId;
	
	@Column(name="stu_id")
	private String stuId;
	
	@Column(name="stu_name")
	private String stuName;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getStuId() {
		return stuId;
	}

	public void setStuId(String stuId) {
		this.stuId = stuId;
	}

	public String getStuName() {
		return stuName;
	}

	public void setStuName(String stuName) {
		this.stuName = stuName;
	}

	public DataClass(String id, String classId,String stuId, String stuName) {
		super();
		this.classId = classId;
		this.id = id;
		this.stuId = stuId;
		this.stuName = stuName;
	}

	public DataClass() {
		super();
	}
	
}
