package core_java;

import java.util.Scanner;

public class BankingManagementSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BankService bank = new BankService();
		boolean status=true;
		while(status) {
			System.out.println("-----Welcome to Bank Management-------");
			System.out.println("1.Register ");
			System.out.println("2.Login");
			System.out.println("3.Withdraw");
			System.out.println("4.Deposit");
			System.out.println("5.Update User");
			System.out.println("6.Delete User");
			System.out.println("7.Display User");
			System.out.println("8.Exit");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				bank.Resigster();
				break;
			case 2:
				bank.Login();
				break;
			case 3:
				bank.withdraw();
				break;
			case 4:
				bank.Deposit();
				break;
			case 5:
				bank.updateUser();
				break;
			case 6:
				bank.DeleteUser();
				break;
			case 7:
				bank.DisplayUser();
				break;
			case 8:
				System.out.println("Thank You!");
				System.exit(0);	
				default:
					System.out.println("Invalid Choice");
			}
			
		}
		

	}

}
