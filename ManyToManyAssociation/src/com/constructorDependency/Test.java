package com.constructorDependency;

public class Test {

	public static void main(String[] args) {
		Courses course1=new Courses("c111","java","30000");
		Courses course2=new Courses("c111","python","20000");
		Courses course3=new Courses("c111","oracle","10000");
		Courses [] courses1= {course1,course2,course3};
		Courses [] courses2= {course1,course2};
		Courses [] courses3= {course2,course3};
		
		Student std1=new Student("s-111","shankar","9090909090","pn palli",courses1);
		Student std2=new Student("s-222","karthik","9191919191","pinnadari",courses2);
		Student std3=new Student("s-333","bhanu","92929292292","pn palli",courses3);
		
		std1.getStudentDetails();
		std2.getStudentDetails();
		std3.getStudentDetails();
		
		
		

	}

}
