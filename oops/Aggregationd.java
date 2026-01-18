package com.oops;
class Teacher{
	String name;
	Teacher(String name){
		this.name=name;
	}
}
class Department {
 String depname;
 Teacher teacher;
 Department(String depname,Teacher teacher){
	 this.depname=depname;
	 this.teacher=teacher;
 }
 void show() {
	 System.out.println("Department: "+depname);
	 System.out.println("Teacher: "+teacher.name);
 }
}
 public class Aggregationd {
	 public static void main(String[] args) {
		 Teacher t=new Teacher("Aamir");
		 Department d=new Department("Department",t);
		 d.show();
	 }
}
