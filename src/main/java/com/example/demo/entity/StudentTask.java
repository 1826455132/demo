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
@Table(name="student_task")
public class StudentTask {
	
	@Id
	private String id;
	private String sno;
	
	@Column(name="teacher_task_id")
	private String teacherTaskid;
	
	@Column(name="code_file")
	private String codeFile;
	
	public StudentTask(String id, String teacherTaskid, String sno, String file) {
		super();
		this.id = id;
		this.teacherTaskid = teacherTaskid;
		this.sno = sno;
		this.codeFile = file;
	}

	public String getFile() {
		return codeFile;
	}

	public void setFile(String file) {
		this.codeFile = file;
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

	public String getTeacherTaskid() {
		return teacherTaskid;
	}

	public void setTeacherTaskid(String teacherTaskid) {
		this.teacherTaskid = teacherTaskid;
	}

	public StudentTask() {
		super();
	}
}
