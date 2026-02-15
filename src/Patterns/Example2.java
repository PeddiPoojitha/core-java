package Patterns;
import java.util.*;

public class Example2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			String str=" ";
			for(int j=1;j<=n*2;j++) {
				str+="*";
			}
			System.out.println(str);
		}
		sc.close();
		
		
		
	}

}
