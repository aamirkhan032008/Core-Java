package com.String;
class Employee{
	Employee setName(String name) {
		System.out.println("Name "+ name);
		return this;
	}
	Employee setId(int id) {
		System.out.println("ID "+ id);
		return this;
	}
	Employee setSalary(double salary) {
		System.out.println("Salary "+ salary);
		return this;
	}
}
public class CustomizeMethodChaining {
public static void main(String[] args) {
	Employee emp=new Employee();
	emp.setName("Aamir")
	.setId(25)
	.setSalary(30000);
}
}
