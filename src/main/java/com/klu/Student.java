package com.klu;

import org.springframework.beans.factory.annotation.Autowired;

public class Student 
{
	@Autowired
	public Course course;
	public void display()
	{
		System.out.println("course name is : "+course.getCourseName());
	}
	
}
