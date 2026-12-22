package com.example.demo.entity;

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
@Table(name="student")
public class Student {
	@Id
	private String id;
	
	private String sno;
	
	private String name;

	public Student(String id, String sno, String name) {
		super();
		this.id = id;
		this.sno = sno;
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSno() {
		return sno;
	}

	public void setSno(String sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Student() {
		super();
	}
}
