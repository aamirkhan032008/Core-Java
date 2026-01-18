package com.collection;
import java.util.*;
class Employee implements Comparable<Object>{
	String name;
	int eid;
	Employee(String name, int eid){
		this.name=name;
		this.eid=eid;
	}
	public String toString() {
		return name+"--"+eid;
	}
	public int compareTo(Object obj) {
		int eid1=this.eid;
		Employee e=(Employee)obj;
		int eid2=e.eid;
		if(eid1<eid2) {
			return -1;
		}
		else if(eid1 > eid2) {
			return +1;
		}
		else {
			return 0;
		}
	}
}
public class ComComDemo {
@SuppressWarnings({ "unchecked", "rawtypes" })
public static void main(String[] args) {
	Employee e1=new Employee("Aamir",28);
	Employee e2=new Employee("fiayaz",89);
	Employee e3=new Employee("huzaifa",31);
	Employee e4=new Employee("yasir",39);
	Employee e5=new Employee("saqlain",10);
	TreeSet ts =new TreeSet();
	ts.add(e1);
	ts.add(e2);
	ts.add(e3);
	ts.add(e4);
	ts.add(e5);
	System.out.println(ts);
	TreeSet t=new TreeSet(new empComparator());
	t.add(e1);
	t.add(e2);
	t.add(e3);
	t.add(e4);
	t.add(e5);
	System.out.println(t);
}
}
class empComparator implements Comparator<Object>{
	public int compare(Object obj1,Object obj2) {
	Employee e1=(Employee)obj1;
	Employee e2=(Employee)obj2;
	String s1=e1.name;
	String s2=e2.name;
	return s1.compareTo(s2);
	}
}