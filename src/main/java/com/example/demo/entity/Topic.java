package com.example.demo.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="topic")
public class Topic {
	@Id
	private String id;
	private String title;
	private String detailFile;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDetailFile() {
		return detailFile;
	}
	public void setDetailFile(String detailFile) {
		this.detailFile = detailFile;
	}
	public Topic(String id, String title, String detailFile) {
		super();
		this.id = id;
		this.title = title;
		this.detailFile = detailFile;
	}
	public Topic() {
		super();
	}
	
	
}
