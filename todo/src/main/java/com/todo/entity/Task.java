package com.todo.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="task")
public class Task {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long taskId;
		
	@Column(name="task_headline",nullable=false)
	private String taskHeadline;
	
	@Column(name="task_description",nullable=false)
	private String taskDescription;
	
	@Column(name="task_start_date")
	private LocalDate taskStartDate;
	
	@Column(name="task_end_date")
	private LocalDate taskEndDate;
	
	@Column(name="is_finished")
	private Boolean isFinished;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_id")
	private UserDetails userDetails;

	public Long getTaskId() {
		return taskId;
	}

	public void setTaskId(Long taskId) {
		this.taskId = taskId;
	}

	public String getTaskHeadline() {
		return taskHeadline;
	}

	public void setTaskHeadline(String taskHeadline) {
		this.taskHeadline = taskHeadline;
	}

	public String getTaskDescription() {
		return taskDescription;
	}

	public void setTaskDescription(String taskDescription) {
		this.taskDescription = taskDescription;
	}

	public LocalDate getTaskStartDate() {
		return taskStartDate;
	}

	public void setTaskStartDate(LocalDate taskStartDate) {
		this.taskStartDate = taskStartDate;
	}

	public LocalDate getTaskEndDate() {
		return taskEndDate;
	}

	public void setTaskEndDate(LocalDate taskEndDate) {
		this.taskEndDate = taskEndDate;
	}

	public Boolean getIsFinished() {
		return isFinished;
	}

	public void setIsFinished(Boolean isFinished) {
		this.isFinished = isFinished;
	}

	public UserDetails getUserDetails() {
		return userDetails;
	}

	public void setUserDetails(UserDetails userDetails) {
		this.userDetails = userDetails;
	}

	@Override
	public String toString() {
		return "Task [taskId=" + taskId + ", taskHeadline=" + taskHeadline + ", taskDescription=" + taskDescription
				+ ", taskStartDate=" + taskStartDate + ", taskEndDate=" + taskEndDate + ", isFinished=" + isFinished
				+ ", userDetails=" + userDetails + "]";
	}

	public Task() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Task(Long taskId, String taskHeadline, String taskDescription, LocalDate taskStartDate,
			LocalDate taskEndDate, Boolean isFinished) {
		super();
		this.taskId = taskId;
		this.taskHeadline = taskHeadline;
		this.taskDescription = taskDescription;
		this.taskStartDate = taskStartDate;
		this.taskEndDate = taskEndDate;
		this.isFinished = isFinished;
	}

	

	
	
	
	
	
	

}
