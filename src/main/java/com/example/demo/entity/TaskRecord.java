package com.example.demo.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;


/**
 * @author LH
 *
 */
@Data
@Entity
@Table(name="task_record")
public class TaskRecord {
	@Id
	private String id;
	
	@Column(name="student_taks_id")
	private String studentTaskid;

	@Column(name="code_file")
	private String codeFile;
	
	public TaskRecord(String id, String studentTaskid, String code) {
		super();
		this.id = id;
		this.codeFile = code;
		this.studentTaskid = studentTaskid;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCode() {
		return codeFile;
	}

	public void setCode(String codeFile) {
		this.codeFile = codeFile;
	}
	
	public String getStudentTaskid() {
		return studentTaskid;
	}

	public void setStudentTaskid(String studentTaskid) {
		this.studentTaskid = studentTaskid;
	}

	public TaskRecord() {
		super();
	}
}
