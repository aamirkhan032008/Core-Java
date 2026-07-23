package com.oops;

class User{
	private int userid;
	private String username;
	
	public void setUserid(int uid) {
		userid=uid;
	}
	public int getUserid() {
		return userid;
	}
	public void setUsername(String name) {
		username=name;
	}
	public String getUsername() {
		return username;
	}
}
public class Accountuser {
	public static void main(String[] args) {
		User ur=new User();
		ur.setUserid(25);
		System.out.println(ur.getUserid());
		ur.setUsername("Aamir");
		System.out.println(ur.getUsername());
	}	
	}
