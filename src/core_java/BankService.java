package core_java;

import java.io.FileWriter;
import java.util.HashMap;
import java.util.Scanner;


public class BankService implements Bankoperations{
	HashMap<String,User>h=new HashMap<>();
	Scanner sc=new Scanner(System.in);
	 User currentUser = null;
	
	 public void saveUserToFile(User user) {
		 try {
			 FileWriter fw=new FileWriter("users.txt",true);
			 fw.write(
					 user.getId()+","+
			         user.username+","+
			         user.getUsername()+","+
				     user.getPassword()+","+
			         user.contact+","+
				     user.getBalance()+"\n"
			  );
			 fw.close();
		 }
		 catch(Exception e) {
			 System.out.println("error saving user");
		 }
	 }
	public void Resigster() {
		try {
			System.out.println("enter id:");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("enter name:");
			String name=sc.nextLine();
			System.out.println("enter username:");
			String username=sc.nextLine();
			if(h.containsKey(username)) {
				System.out.println("username already existed.......");
				return;
				
			}
			System.out.println("enter the password:");
			String password=sc.nextLine();
			System.out.println("enter contact:");
			String contact=sc.nextLine();
			System.out.println("enter inital balance");
			double balance=sc.nextDouble();
			User u = new User(
				    id,
				    name,
				    username,
				    password,
				    contact,
				    balance 
				);
			h.put(username,u);
			saveUserToFile(u);
			System.out.println("Registration Successfull.....");
			
		}
		catch(Exception e){
			System.out.println("invalid data");
			
		}
		
	}
	@Override
	public void Login() {
		sc.nextLine();
		System.out.println("enter username:");
		String username=sc.nextLine();
		System.out.println("enter password:");
		String password=sc.nextLine();
		if(h.containsKey(username)) {
			User u=h.get(username);
			if(u.getPassword().equals(password)) {
				currentUser=u;
				System.out.println("Login succesfully.........");
				
			}
			else {
				System.out.println("User Not Found");
			}
		}
	}
	public void Deposit() {
		if(currentUser==null) {
			System.out.println("Please Login");
			return;
			
		}
		try {
			System.out.println("enter amount:");
			double amount=sc.nextDouble();
			currentUser.deposit(amount);
			System.out.println("Amount deposited successfully.....");
			System.out.println("Current Balance:"+currentUser.getBalance());
		}
		catch(Exception e) {
			System.out.println();
		}
	}
	public void withdraw() {
		if(currentUser==null) {
			System.out.println("Please Login");
			return;
			
		}
		System.out.println("enter amount:");
		double amount=sc.nextDouble();
		boolean status = currentUser.withdraw(amount);
		if(status) {
			System.out.println("withdraw successfully");
		}
		else {
			System.out.println("insufficent amount");
		}	
	}
	public void updateUser() {
		System.out.println("enter user name");
		String username=sc.next();
		if(h.containsKey(username)) {
			User u=h.get(username);
			System.out.println("enter new name");
			String name=sc.nextLine();
			u.setName(name);
			
		}
	}
	public void DeleteUser() {
		System.out.println("enter name:");
		String username=sc.next();
		if(h.containsKey(username)) {
			h.remove(username);
			if(currentUser!=null && currentUser.getUsername().equals(username)) {
				currentUser=null;
				
			}
			System.out.println("User Delete successfully..");
		}
		else {
			System.out.println("User Not Found");
		}
		
	}
	public void DisplayUser() {
		if(currentUser==null) {
			System.out.println("please Login First....");
			return;
		}
		currentUser.Display();
	}
	

}
