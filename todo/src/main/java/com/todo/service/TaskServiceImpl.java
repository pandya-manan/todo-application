package com.todo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.entity.LoginDetailsDTO;
import com.todo.entity.Task;
import com.todo.entity.UserDetails;
import com.todo.repository.TaskRepository;
import com.todo.repository.UserRepository;

@Service
public class TaskServiceImpl implements TaskService{
	
	@Autowired
	private TaskRepository taskRepo;
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public void saveUser(UserDetails userDetails) {
		userRepo.save(userDetails);
		
	}

	@Override
	public String loginUser(LoginDetailsDTO loginDetailsDTO) {
		UserDetails foundUser=userRepo.findUserByUserLoginName(loginDetailsDTO.getUsername());
		if(foundUser==null)
		{
			String errorMessage="Invalid credentials";
			return errorMessage;
		}
		String message="Login done successfully!";
		return message;
		
	}

	@Override
	public UserDetails findByLoginName(String name) {
		UserDetails foundUser=userRepo.findUserByUserLoginName(name);
		return foundUser;
	}

	@Override
	public void addTask(Task task, String username) {
		UserDetails foundUser = userRepo.findUserByUserLoginName(username);
	    task.setUserDetails(foundUser); // associate task with user
	    taskRepo.save(task);  
		
	}

	
	@Override
	public void markTaskFinished(Long taskId, String username) {
        Task task = taskRepo.findById(taskId).orElseThrow();
        if (task.getUserDetails().getUserLoginName().equals(username)) {
            task.setIsFinished(true);
            taskRepo.save(task);
        }
    }

	@Override
    public void deleteTask(Long taskId, String username) {
        Task task = taskRepo.findById(taskId).orElseThrow();
        if (task.getUserDetails().getUserLoginName().equals(username)) {
            taskRepo.delete(task);
        }
    }

	@Override
    public Task getTaskByIdAndUsername(Long taskId, String username) {
        Task task = taskRepo.findById(taskId).orElseThrow();
        if (!task.getUserDetails().getUserLoginName().equals(username)) {
            throw new RuntimeException("Unauthorized");
        }
        return task;
    }

	@Override
    public void updateTask(Long taskId, Task updatedTask, String username) {
        Task task = getTaskByIdAndUsername(taskId, username);
        task.setTaskHeadline(updatedTask.getTaskHeadline());
        task.setTaskDescription(updatedTask.getTaskDescription());
        task.setTaskStartDate(updatedTask.getTaskStartDate());
        task.setTaskEndDate(updatedTask.getTaskEndDate());
        taskRepo.save(task);
    }

}
