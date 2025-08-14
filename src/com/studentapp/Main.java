package com.studentapp;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************** Student Management System **************");
		System.out.println("************* Welcome *************");
		
		Student s1;
		s1= new Student("Kajal",22,"S-123");
		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("DSA");
		//System.out.println(s1);
		s1.printStudentInfo();
		
	Student s2 = new Student("Uday",21,"S-12");	
		s2.enrollCourse("JAVA");
		s2.printStudentInfo();
		//System.out.println(s2);
		
		
		Student s3 = new Student("Rity",25,"S-1223");	
		s3.enrollCourse("DevOps");
		s3.printStudentInfo();
		//System.out.println(s3);
	}

}
