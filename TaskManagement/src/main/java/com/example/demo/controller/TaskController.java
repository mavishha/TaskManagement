package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.customexception.ResourceNotfound;
import com.example.demo.modell.Task;
import com.example.demo.repository.TaskRepo;


@RestController
@RequestMapping("/task")
@CrossOrigin(origins="http://localhost:4200")
public class TaskController {
	@Autowired
	private TaskRepo taskrepo;
	
	@GetMapping("/getTask")
	
	public List<Task> getTasks(){
		return taskrepo.findAll();
	}
//	@GetMapping("/getOne/{id}")
//	public Optional<Task> getOneTask(@PathVariable Long id) {
//		return taskrepo.findById(id);
//	}
	@PostMapping("/addtask") 
	public Task addTask(@RequestBody Task task) {
		return taskrepo.save(task);
	}
	@PostMapping("/addtask1")
	public Task createTask(@RequestParam String title,@RequestParam String status) {
		Task t1=new Task();
		t1.setTitle(title);
		t1.setStatus(status);
		return taskrepo.save(t1);
	}
	
	@GetMapping("/getOne/{id}")
	public Task getOneTask(@PathVariable Long id) {
		return taskrepo.findById(id).orElseThrow(()->new ResourceNotfound("resource not found with this id: "+id));
	}
	@PutMapping("edit/{id}")
	public Task editTask(@PathVariable Long id,@RequestBody Task task) {
;		Task t1=taskrepo.findById(id).orElseThrow(()->new ResourceNotfound("rource not found "+id));
		t1.setTitle(task.getTitle());
		t1.setDescription(task.getDescription());
		t1.setStatus(task.getStatus());
		t1.setDuedate(task.getDuedate());
		
		return taskrepo.save(t1);
	}
	@DeleteMapping("/delete/{id}")
	@ResponseStatus(value = HttpStatus.NO_CONTENT)
	public String deleteTask(@PathVariable Long id) {
		Task task1= taskrepo.findById(id).orElseThrow(()->new ResourceNotfound("rousource not found"));
		taskrepo.delete(task1);
		return "successfully deleted "+id;
	}
	
}
