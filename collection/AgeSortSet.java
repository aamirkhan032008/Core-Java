package com.collection;
import java.util.*;
class Student{
	int age;
	String name;
	Student(int age,String name){
		this.age=age;
		this.name=name;
	}
public String toString() {
	return age+" "+name;
}
}
public class AgeSortSet {
public static void main(String[] args) {
	SortedSet<Student> ss =new TreeSet<>((s1,s2)->s1.age-s2.age);
	ss.add(new Student(20,"Aamir"));
	ss.add(new Student(29,"Khan"));
	ss.add(new Student(22,"Moiez"));
	System.out.println(ss);
}
}
