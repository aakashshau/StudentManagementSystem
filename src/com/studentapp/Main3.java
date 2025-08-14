package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************** Student Management System **************");
		System.out.println("************* Welcome *************");

		studentList = new ArrayList<Student>();

		Student s1;
		s1 = new Student("Kajal", 22, "S-123");
		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("DSA");

		Student s2 = new Student("Uday", 21, "S-12");
		s2.enrollCourse("JAVA");

		Student s3 = new Student("Rity", 25, "S-1223");
		s3.enrollCourse("DevOps");

		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		Student result = findStudentById("S-123");
		System.out.println("Result " + result);
		sortByName();
	}

	public static Student findStudentById(String studentId) {
		Student result = null;
		try {
			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found !!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID" + studentId + " not found !!");
		}
		return result;
	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
				
			/*	new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}

		};
		*
		*/
		
		Collections.sort(studentList,studentNameComparator);
		System.out.println(studentList);
	}
}
