package com.oops;

class UserAccount{
	private int user_id;
	private String usernam;
	public void setUser_id(int uid) {
		user_id=uid;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUsername(String uname) {
		usernam=uname;
	}
	public String getUsername() {
		return usernam;
	}
}
public class Encapsulation {
public static void main(String[] args) {
	UserAccount ac=new UserAccount();
	ac.setUser_id(28);
	System.out.println(ac.getUser_id());
	ac.setUsername("Aamir Khan");
	System.out.println(ac.getUsername());
}
}