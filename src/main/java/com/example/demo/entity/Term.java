package com.example.demo.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="term")
public class Term {
	@Id
	private String id;
	private String year;
	private int number;
	public String getId() {
		return id;
	}
	public Term() {
		super();
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public Term(String id, String year, int number) {
		super();
		this.id = id;
		this.year = year;
		this.number = number;
	}
	
}
