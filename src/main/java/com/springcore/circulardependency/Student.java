package com.springcore.circulardependency;

public class Student {
	private Teacher teacher;
	
	public Student() {
		System.out.println("Student objec Created.");
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
	    System.out.println("Teacher Injected Into Student");
		this.teacher = teacher;
	}
	public void show() {
		System.out.println("Student Bean");
	}
	
}
