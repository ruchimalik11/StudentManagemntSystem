package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

	private static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {

		System.out.println("************Student Management System *******************");
		System.out.println("***********Welcome***********");
		scanner = new Scanner(System.in);
		studentList = new ArrayList<Student>();
		while(true) {
		System.out.println("Select an option....");
		System.out.println("1. Register a student");
		System.out.println("2. Find Student with stsudentId");
		System.out.println("3. List All Student Information");
		System.out.println("4. List Student Information in Sorted Order");
		System.out.println("5. Exit");
		int option = scanner.nextInt();
		switch (option) {
		case 1:
			enrollStudent(scanner);
			break;
		case 2:
			findStudentById(scanner);
			break;
		case 3:
			printAllStudentData();
			break;
		case 4:
			sortByname();
			break;
		case 5:
			exit();
			return;

		default:
			System.out.println("Invalid option selected!...Enter between 1 to 5");
		}}

	}

	private static void exit() {
		System.out.println("Goodbye!!!!!!!");
System.exit(0);
	}

	private static void sortByname() {
		Comparator<Student> studentNameComaparator=(o1, o2)-> o1.getName().compareTo(o2.getName());
		Collections.sort(studentList, studentNameComaparator);
		printAllStudentData();
	}

	private static void printAllStudentData() {
		
		if(studentList.size()>0) {
	System.out.println("-----------------PRINT All Student Data-------------------");	
		for(Student student: studentList) {
			student.printStudentInfo();
		}
		System.out.println("-----------------*************-----------------");
		}
		else {
			
			System.err.println("Student list is empty!! No student records found");
		}
	}

private static void findStudentById(Scanner scanner2) {
	
Student studentFound = null;
System.out.println("Enter the student Id");
String studentId=scanner2.next();
try {
	studentFound = studentList.stream().filter(student->student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
			.orElseThrow(() -> new RuntimeException("No data found"));

} catch (RuntimeException e) {
	System.err.println("Student with id " + studentId + " not found!!");

}
studentFound.printStudentInfo();
}

	

	private static void enrollStudent(Scanner scanner2) {
		// TODO Auto-generated method stub
		System.out.println("Enter the student name");
		String studentName= scanner2.next();
		System.out.println("Enter the student age");
		int studentAge=scanner2.nextInt();
		System.out.println("Enter the student Id");
		String studentId=scanner2.next();
		
		Student newStudent= new Student(studentName, studentAge,studentId);
		studentList.add(newStudent);
		while(true) {
			System.out.println("Enter the course to be enrolled!!");
			String courseName= scanner2.next();
			if(courseName.equalsIgnoreCase("done")) {
				break;//exit from the loop you will use the break1
				
			}
	
		newStudent.enrollCourse(courseName);
		}

		newStudent.printStudentInfo();
	}
	
	
}