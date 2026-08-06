package com.springcore.circulardependency;

public class Teacher {
	private Student student;
	
	public Teacher() {
		System.out.println("Teacher Object Created.");
	}
	
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		System.out.println("Student Injected Into Teacher");
		this.student = student;
	}


	public void Show() {
		System.out.println("Teacher Bean");
	}
}
