package com.SetterMethodDependency;



public class Students {
	private String sid;
	private String sname;
	private String smobile;
	private String saddress;
	private Courses []  courses;
	public String getSid() {
		return sid;
	}
	public void setSid(String sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSmobile() {
		return smobile;
	}
	public void setSmobile(String smobile) {
		this.smobile = smobile;
	}
	public String getSaddress() {
		return saddress;
	}
	public void setSaddress(String saddress) {
		this.saddress = saddress;
	}
	public Courses[] getCourses() {
		return courses;
	}
	public void setCourses(Courses[] courses) {
		this.courses = courses;
	}
	

	public void getStudentsDetails() {
		System.out.println("student details");
		System.out.println("------------------------");
		System.out.println("student id : "+sid);
		System.out.println("student name : "+sname);
		System.out.println("student mobile : "+smobile);
		System.out.println("student address : "+saddress);
	System.out.println("=====================");
	
	System.out.println("courses details");
	System.out.println("===================");
	System.out.println("\tcourseid"+"\t\tcoursename"+"\t\tcoursecost");
	System.out.println("-------------------------------------------------------");
	for(Courses course:courses) {
		System.out.print("\t"+course.getCid()+"\t");
		System.out.print("\t" +course.getCname()+"\t");
		System.out.print("\t"+course.getCcost()+"\n");
		System.out.println("--------------------------------------------------------");
		
		
	}
}
}
