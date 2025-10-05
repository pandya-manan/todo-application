package com.todo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="user_details")
public class UserDetails {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long userId;
	
	@Column(name="user_name")
	private String userName;
	
	@Column(name="user_login_name",nullable=false,unique=true)
	private String userLoginName;
	
	@Column(name="user_password",nullable=false)
	private String userPassword;
	
	@OneToMany(mappedBy="userDetails",cascade=CascadeType.ALL,orphanRemoval=true)
	private List<Task> tasks=new ArrayList<>();

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserLoginName() {
		return userLoginName;
	}

	public void setUserLoginName(String userLoginName) {
		this.userLoginName = userLoginName;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public List<Task> getTasks() {
		return tasks;
	}

	public void setTasks(List<Task> tasks) {
		this.tasks = tasks;
	}

	public UserDetails(long userId, String userName, String userLoginName, String userPassword, List<Task> tasks) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userLoginName = userLoginName;
		this.userPassword = userPassword;
		this.tasks = tasks;
	}

	@Override
	public String toString() {
		return "UserDetails [userId=" + userId + ", userName=" + userName + ", userLoginName=" + userLoginName
				+ ", userPassword=" + userPassword + ", tasks=" + tasks + "]";
	}

	public UserDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	

}
