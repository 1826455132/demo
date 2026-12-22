package com.example.demo.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;


@Data
@Entity
@Table(name="teacher")
public class Teacher {
	
	@Id
	private String id;
	private String tno;
	private String name;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTno() {
		return tno;
	}
	public void setTno(String tno) {
		this.tno = tno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Teacher(String id, String tno, String name) {
		super();
		this.id = id;
		this.tno = tno;
		this.name = name;
	}
	public Teacher() {
		super();
	}
}
