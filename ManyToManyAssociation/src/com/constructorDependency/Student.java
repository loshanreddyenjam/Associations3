package com.constructorDependency;

public class Student {
	private String sid;
	private String sname;
	private String smobile;
	private String saddress;
	private Courses []  courses;
	
	Student(String sid,String sname,String smobile,String saddress,Courses[] courses){
		this.sid=sid;
		this.sname=sname;
		this.smobile=smobile;
		this.saddress=saddress;
		this.courses=courses;
	}
	public void getStudentDetails() {
		System.out.println("student details");
		System.out.println("------------------------");
		System.out.println("student id : "+sid);
		System.out.println("student name : "+sname);
		System.out.println("student mobile : +smobile");
		System.out.println("student address : "+saddress);
	System.out.println("=====================");
		
		System.out.println("courses details");
		System.out.println("===================");
		for(Courses course:courses) {
			System.out.println("course id : "+course.getCid());
			System.out.println("course name :" +course.getcname());
			System.out.println("course cost : "+course.getccost());
			System.out.println("------------------------------------");
			
			
		}
		
		
	}
	
	
	

}
