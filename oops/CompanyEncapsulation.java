package com.oops;
class Employee{
	private int emp_id;
	public void setEmp_id(int eid) {
		emp_id= eid;
	}
	public int getEmp_id() {
		return emp_id;
	}
}
public class CompanyEncapsulation {
public static void main(String[] args) {
	Employee emp = new Employee();
	emp.setEmp_id(28);
	System.out.println(emp.getEmp_id());
}
}