package com.oops;

public class Student {
int std_id;
String stdname;
static String collage="RJCollege";
Student(int std_id,String stdname){
	this.std_id=std_id;
	this.stdname=stdname;
}
void show() {
	System.out.println(std_id+" "+stdname+" "+collage);
}
public static void main(String[] args) {
	Student std=new Student(28,"Aamir kahn");
	std.show();
	Student std1=new Student(22,"Aaftab kahn");
	std1.show();
}
}
