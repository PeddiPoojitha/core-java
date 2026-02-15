package Patterns;
import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			String str=" ";
			for(int j=1;j<=n;j++) {
				str+="*";
				
			}
			System.out.println(str);
		}
		sc.close();
		
		

	}

}
