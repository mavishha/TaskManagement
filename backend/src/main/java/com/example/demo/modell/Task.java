package com.example.demo.modell;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="taskTabele")
public class Task {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String description;
	private String status;
	private String duedate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getDuedate() {
		return duedate;
	}
	public void setDuedate(String duedate) {
		this.duedate = duedate;
	}
	@Override
	public String toString() {
		return "Task [Id=" + id + ", title=" + title + ", description=" + description + ", status=" + status
				+ ", Duedate=" + duedate + "]";
	}
	public Task(Long id, String title, String description, String status, String duedate) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.status = status;
		 this.duedate = duedate;
	}
	 public Task() {
	    }
	
	
	
	
}
