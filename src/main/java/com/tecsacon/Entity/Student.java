package com.tecsacon.Entity;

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
@Table
public class Student {

	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="student_id")
	private int id;
	
	@Column(name="Student_name", length = 50 , nullable = false, updatable = true)
	private String name;
	
	@OneToMany(mappedBy = "std" ,cascade = {
			 CascadeType.PERSIST , CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH
	})
	private List<Course> courseList= null;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Course> getCourseList() {
		return courseList;
	}

	public void setCourseList(List<Course> courseList) {
		this.courseList = courseList;
	}

	public Student(int id, String name, List<Course> courseList) {
		super();
		this.id = id;
		this.name = name;
	}

	public Student() {
		super();
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", courseList=" + courseList + "]";
	}
	
	//Scaffolding
	public void add(Course c) {
		if(courseList == null || courseList.isEmpty()) {
			courseList = new ArrayList<Course>();
		}
		courseList.add(c);
		c.setStd(this);
		System.out.println(c);
	}
}
