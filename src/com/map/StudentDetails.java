package com.map;

import java.util.Hashtable;
import java.util.Scanner;

public class StudentDetails {
	static Hashtable<Integer,String>h=new Hashtable<>();
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		 int choice;

	        while (true) {

	            displayMenu();
	            choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    addStudent();
	                    break;

	                case 2:
	                    searchStudent();
	                    break;

	                case 3:
	                    updateStudent();
	                    break;

	                case 4:
	                    removeStudent();
	                    break;

	                case 5:
	                    displayAllStudents();
	                    break;

	                case 6:
	                    checkStudentExists();
	                    break;

	                case 7:
	                    totalStudents();
	                    break;

	                case 8:
	                    exitApp();
	                    break;

	                default:
	                    System.out.println("Valid Choice!");
	            }
	        }
	    }

	    public static void displayMenu() {
	        System.out.println("\n========= STUDENT MANAGEMENT SYSTEM =========");
	        System.out.println("1. Add Student");
	        System.out.println("2. Search Student");
	        System.out.println("3. Update Student");
	        System.out.println("4. Remove Student");
	        System.out.println("5. Display All Students");
	        System.out.println("6. Check Student Exists");
	        System.out.println("7. Total Students");
	        System.out.println("8. Exit");
	        System.out.print("Enter Your Choice: ");
	    }
	    public static void addStudent() {
	    	System.out.println("enter the id");
	    	int id = sc.nextInt();
	        sc.nextLine();
	        if (h.containsKey(id)) {
	            System.out.println("Student ID already exists!");
	        } else {
	            System.out.print("Enter Student Name: ");
	            String name = sc.nextLine();
	            h.put(id, name);
	            System.out.println("Student Added Successfully!");
	        }
	    }
	    public static void searchStudent() {
	     	System.out.println("enter the search id:");
	     	int searchId = sc.nextInt();
	        sc.nextLine();
	        if (h.containsKey(searchId)) {
	            System.out.println("search found: id"+searchId+",name=" + h.get(searchId));  	
	        }else {
	        	System.out.println("student not found");
	        }
	    }
	    public static void updateStudent() {
	    	System.out.println("enter the id");
	     	int Id = sc.nextInt();
	        sc.nextLine();
	        if (h.containsKey(Id)) {
	            System.out.println("enter the name");
	            String name=sc.next();
	            h.put(Id, name);
	            System.out.println("student updated succesfully");
	        }else {
	        	System.out.println("student not found");
	        }
	    }
	    public static void removeStudent() {
	     	System.out.println("enter the id");
	     	int Id = sc.nextInt();
	     	 sc.nextLine();
	     	 if (h.containsKey(Id)) {
	     		 h.remove(Id);
	     		 System.out.println("Student removed succesfully");
	     	 }
	     	 else {
	     		 System.out.println("student not found");
	     	 }
	    }
	    public static void displayAllStudents() {
	    	    if(h.isEmpty()) {
	    	    	   System.out.println("students not found");
	    	    }
	    	    else {
	    		  System.out.println("student records");
	    		  for(Integer key:h.keySet()) {
	    			System.out.println("ID:"+key+"Name:"+h.get(key));
	    		   }
	    	   }
	    }
	    public static void checkStudentExists() {
	    	    System.out.print("Enter Student ID: ");
	        int Id = sc.nextInt();
	        if (h.containsKey(Id)) {
	            System.out.println("student exists");
	        }else {
	        	System.out.println("student not exist");
	        }
	        
	    }
	    public static void  totalStudents() {
	    	System.out.println("total student"+h.size());
	    }
	    public static void exitApp() {
	    	System.out.println("exit");
	    	sc.close();
	    	System.exit(0);
    	 	    	
	    	
	}
	    
}



