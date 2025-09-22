package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();// initialization of courses

		}
	}

	private boolean validateStudentId(String studentId2) {
		String studentIdRegex = "S-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId2);// creates a matcher to compare the given string
																		// against the regex
		if (studentIdMatcher.matches()) {

			return true;
		} else {
			System.err.println("Invalid Student Id---Use the format S-1232");
		}
		return false;

	}

	public void enrollCourse(String course) {

		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " successfully");
			} else {
				System.err.println("Student is already enrolled to the course " + course);

			}
		}
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public void printStudentInfo() {

		System.out.println("=========Student information==========");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student Id:" + studentId);
		System.out.println("Enrolled for " + courses);

	}

	// validation methods

	public boolean validateAge(int age) {

		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age!! Student Age needs to be between 19 & 35");
			return false;

		}
	}

	public boolean validateName(String name) {
		// kajal, KAJAL, Kajal, KaJAL Talreja
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!!! Please enter alphabets only");
			return false;
		}

	}

	public boolean validateCourseName(String course) {

		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {

			return true;
		} else {
			System.err.println("Invalid Course Name!!! Please select courses from the list!![Java, DSA, DevOps]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public void setCourses(List<String> courses) {
		this.courses = courses;
	}

}
