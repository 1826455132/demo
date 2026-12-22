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
@Table(name="code")
public class Code {
	
	@Id
	private String id;
	
	@Column(name="code_file")
	private String codeFile;
	
	@Column(name="record_num")
	private String recordNum;
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Code(String id, String code, String recordNum) {
		super();
		this.id = id;
		this.codeFile = code;
		this.recordNum = recordNum;
	}

	public String getCode() {
		return codeFile;
	}

	public void setCode(String code) {
		this.codeFile = code;
	}

	public String getRecordNum() {
		return recordNum;
	}

	public void setRecordNum(String recordNum) {
		this.recordNum = recordNum;
	}

	public Code() {
		super();
	}
}
