package com.constructorDependency;

public class Courses {
	private String cid;
	private String cname;
	private String ccost;
	
	Courses(String cid,String cname,String ccost){
		this.cid=cid;
		this.cname=cname;
		this.ccost=ccost;
	}
	
	public String getCid() {
		return cid;
		
	}
	public String getcname() {
		return cname;
	}
	public String getccost() {
		return ccost;
	}

}
