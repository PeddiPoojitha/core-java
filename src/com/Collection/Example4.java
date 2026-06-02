package com.Collection;

import java.util.ArrayList;
import java.util.Iterator;
class Employee{
	int id;
	String name;
	double sal;
	public Employee(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
    public String toString() {
        return id + " " + name + " " + sal;
    }	
}

public class Example4 {

	public static void main(String[] args) {
		ArrayList<Employee>emp=new ArrayList<Employee>();
		emp.add(new Employee(12,"poojitha",3000));
		emp.add(new Employee(21,"likitha",25000));
		emp.add(new Employee(10,"laxmi",30000));
		emp.add(new Employee(11,"kavya",15000));
		System.out.println(emp);
//		Iterator<Employee>emp1=emp.iterator();
//		while(emp1.hasNext()) {
//			System.out.println(emp1.next());
//		}
		Iterator<Employee>emp2=emp.iterator();
		while(emp2.hasNext()) {
			Employee e=emp2.next();
			if(e.sal<20000) {
				emp2.remove();
			}
//			System.out.println(e);
		}
		Iterator<Employee> finalIt = emp.iterator();
        while (finalIt.hasNext()) {
            System.out.println(finalIt.next());
        }
    }
}
