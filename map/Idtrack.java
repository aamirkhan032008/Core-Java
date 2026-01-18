package com.map;
import java.util.*;
class Employee{
	int id;
	Employee(int id){
		this.id=id;
	}
	public String toString() {
        return "Employee{id=" + id + "}";
    }
}
public class Idtrack {
public static void main(String[] args) {
	IdentityHashMap<Employee,String> m=new IdentityHashMap<>();
	Employee e=new Employee(28);
	Employee s=new Employee(28);
	m.put(e, "khan");
	m.put(s, "Aamir");
	System.out.println(m);
	System.out.println("IdentityHashMap size: "+m.size());
}
}
