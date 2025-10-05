package com.todo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.todo.entity.LoginDetailsDTO;
import com.todo.entity.Task;
import com.todo.entity.UserDetails;
import com.todo.service.TaskService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/todo")
public class ToDoAppController {
	
	@Autowired
	private TaskService taskService;
	
	
	//Show home page
	@GetMapping("/home")
	private String showHomePage()
	{
		return "home";
	}
	
	//Show sign up page
	@GetMapping("/signup")
	private String showSignUpForm(Model model)
	{
		model.addAttribute("user",new UserDetails());
		return "signup";
	}
	
	@PostMapping("/signup")
	private String processSignUp(@ModelAttribute("user")UserDetails userDetails,RedirectAttributes redirectAttribute)
	{
		taskService.saveUser(userDetails);
		redirectAttribute.addFlashAttribute("message","Sign up completed!");
		return "redirect:/todo/login";
	}
	
	//Show login page
	@GetMapping("/login")
	private String showLoginPage(Model model)
	{
		model.addAttribute("userLoginModel", new LoginDetailsDTO());
		return "login";
	}
	
	@PostMapping("/login")
	public String processLogin(@ModelAttribute("userLoginModel") LoginDetailsDTO loginDetailsDTO,
	                           HttpSession session,
	                           RedirectAttributes redirectAttributes) {

	    String message = taskService.loginUser(loginDetailsDTO);

	    if (message.contains("Invalid")) {
	        redirectAttributes.addFlashAttribute("errorMessage", message);
	        return "redirect:/todo/login";
	    }

	    // ✅ store user login name or full object in session
	    session.setAttribute("loggedInUser", loginDetailsDTO.getUsername());
	    redirectAttributes.addFlashAttribute("successMessage", message);

	    return "redirect:/todo/tasks";
	}

	
	@GetMapping("/tasks")
	public String showTasksPage(HttpSession session, Model model) {
	    String username = (String) session.getAttribute("loggedInUser");

	    if (username == null) {
	        return "redirect:/login"; // user not logged in
	    }

	    UserDetails user = taskService.findByLoginName(username);

	    model.addAttribute("userName", user.getUserName());
	    model.addAttribute("tasks", user.getTasks());

	    // ✅ Add blank Task object for the "Add Task" form
	    model.addAttribute("task", new Task());

	    return "tasks"; // Thymeleaf template
	}

	
	@PostMapping("/tasks/add")
	public String addTask(@ModelAttribute Task task, HttpSession session, RedirectAttributes redirectAttrs) {
	    String username = (String) session.getAttribute("loggedInUser");
	    if (username == null) {
	        return "redirect:/login";
	    }

	    taskService.addTask(task, username);
	    redirectAttrs.addFlashAttribute("successMessage", "Task added successfully!");
	    return "redirect:/todo/tasks";
	}


	@PostMapping("/tasks/finish/{id}")
    public String finishTask(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttrs) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return "redirect:/login";

        taskService.markTaskFinished(id, username);
        redirectAttrs.addFlashAttribute("successMessage", "Task marked as completed!");
        return "redirect:/todo/tasks";
    }


	// Delete task
    @PostMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttrs) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return "redirect:/login";

        taskService.deleteTask(id, username);
        redirectAttrs.addFlashAttribute("successMessage", "Task deleted successfully!");
        return "redirect:/todo/tasks";
    }

    // Show edit form
    @GetMapping("/tasks/edit/{id}")
    public String showEditTaskForm(@PathVariable Long id, HttpSession session, Model model) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return "redirect:/login";

        Task task = taskService.getTaskByIdAndUsername(id, username);
        model.addAttribute("task", task);
        return "edit-task"; // separate edit page
    }

    // Update task
    @PostMapping("/tasks/update/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task task, HttpSession session, RedirectAttributes redirectAttrs) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return "redirect:/login";

        taskService.updateTask(id, task, username);
        redirectAttrs.addFlashAttribute("successMessage", "Task updated successfully!");
        return "redirect:/todo/tasks";
    }
    
    @GetMapping("/logout")
    private String showHomePageAfterLogOut(RedirectAttributes redirectAttributes)
    {
    	redirectAttributes.addFlashAttribute("loggedout", "Logged Out Successfully!");
    	return "redirect:/todo/home";
    }


}
