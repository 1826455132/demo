package com.example.demo.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="team_detail")
public class TeamDetail {
	
	@Id
	private String id;
		
	@Column(name="group_lerder")
	private String groupLeader;
	
	@Column(name="group_member")
	private String groupMember;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getGroupLeader() {
		return groupLeader;
	}

	public void setGroupLeader(String groupLeader) {
		this.groupLeader = groupLeader;
	}

	public String getGroupMember() {
		return groupMember;
	}

	public void setGroupMember(String groupMember) {
		this.groupMember = groupMember;
	}

	public TeamDetail(String id, String groupLeader, String groupMember) {
		super();
		this.id = id;
		this.groupLeader = groupLeader;
		this.groupMember = groupMember;
	}

	public TeamDetail() {
		super();
	}
}
