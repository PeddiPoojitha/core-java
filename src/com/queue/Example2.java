package com.queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

class Employee{
	int id;
	String name;
	double salary;
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
}
class Task{
	int taskId;
	String taskName;
	String assignedTo;
	public Task(int taskId, String taskName, String assignedTo) {
		super();
		this.taskId = taskId;
		this.taskName = taskName;
		this.assignedTo = assignedTo;
	}
	@Override
	public String toString() {
		return "Task [taskId=" + taskId + ", taskName=" + taskName + ", assignedTo=" + assignedTo + "]";
	}	
}
class SupportRequest{
	int requestId;
	String employeeName;
	String issue;
	public SupportRequest(int requestId, String employeeName, String issue) {
		super();
		this.requestId = requestId;
		this.employeeName = employeeName;
		this.issue = issue;
	}
	@Override
	public String toString() {
		return "SupportRequest [requestId=" + requestId + ", employeeName=" + employeeName + ", issue=" + issue + "]";
	}
	public void addEmployee() {
		System.out.println("");
		
	}
	
}

public class Example2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Employee> employees=new ArrayList<Employee>();
		LinkedList<Task> tasks=new LinkedList<Task>();
		Queue<SupportRequest> supportQueue=new PriorityQueue<SupportRequest>();
		while(true) {
			System.out.println("----menu------");
			System.out.println("1. Add Employee");
			System.out.println("2. Display Employees");
			System.out.println("3. Assign Task");
			System.out.println("4. Display Tasks");
			System.out.println("5. Add Support Request");
			System.out.println("6. Process Support Request");
			System.out.println("7. Highest Salary");
			System.out.println("8. Increase Salary");
			System.out.println("9. Exit");
			
			
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				
			}
			
		}
		

	}

}
