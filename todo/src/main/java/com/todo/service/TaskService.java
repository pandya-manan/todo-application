package com.todo.service;

import com.todo.entity.LoginDetailsDTO;
import com.todo.entity.Task;
import com.todo.entity.UserDetails;

public interface TaskService {

	void saveUser(UserDetails userDetails);

	String loginUser(LoginDetailsDTO loginDetailsDTO);

	UserDetails findByLoginName(String name);

	void addTask(Task task, String username);

	void markTaskFinished(Long id, String username);

	Task getTaskByIdAndUsername(Long id, String username);

	void updateTask(Long id, Task task, String username);

	void deleteTask(Long taskId, String username);

}
