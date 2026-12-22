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
@Table(name="taskResult")
public class TaskResult {
	@Id
	@Column(name="result_id")
	private String resultId;
	
	@Column(name="student_task_id")
	private String studentTaskId;
	
	private String result;

	public String getResultId() {
		return resultId;
	}

	public void setResultId(String resultId) {
		this.resultId = resultId;
	}

	public String getStudentTaskId() {
		return studentTaskId;
	}

	public void setStudentTaskId(String studentTaskId) {
		this.studentTaskId = studentTaskId;
	}

	public String getResult() {
		return result;
	}

	public TaskResult() {
		super();
	}

	public TaskResult(String resultId, String studentTaskId, String result) {
		super();
		this.resultId = resultId;
		this.studentTaskId = studentTaskId;
		this.result = result;
	}

	public void setResult(String result) {
		this.result = result;
	}
	
	
	
}
