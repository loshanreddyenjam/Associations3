package com.SetterMethodDependency;

public class Test {

	public static void main(String[] args) {
		Courses courses1=new Courses();
		courses1.setCid("c-222");
		courses1.setCname("devops");
		courses1.setCcost("\t₹9000");
		
		Courses courses2=new Courses();
		courses2.setCid("c-333");
		courses2.setCname("\tsql");
		courses2.setCcost("\t₹8000");
		
		Courses courses3=new Courses();
		courses3.setCid("c-444");
		courses3.setCname("ui technology");
		courses3.setCcost("₹11000");
		
		Courses[] course1= {courses1,courses2,courses3};
		Courses[] course2= {courses2,courses3};
		Courses[] course3= {courses1,courses3};
		
		Students std1=new Students();
		std1.setSid("NAFJ0040");
		std1.setSname("loshan reddy");
		std1.setSmobile("9999999999");
		std1.setSaddress("hyderabad");
		std1.setCourses(course1);
		
		Students std2=new Students();
		std2.setSid("NAFJ0042");
		std2.setSname("bharath");
		std2.setSmobile("7777777777");
		std2.setSaddress("chennai");
		std2.setCourses(course2);
		
		Students std3=new Students();
		std3.setSid("NAFJ0041");
		std3.setSname("yoga");
		std3.setSmobile("8888888888");
		std3.setSaddress("bengaluru");
		std3.setCourses(course3);
		
		std1.getStudentsDetails();
		std2.getStudentsDetails();
		std3.getStudentsDetails();
		
		
		
		
	}

}
