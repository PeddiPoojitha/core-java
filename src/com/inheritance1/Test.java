package com.inheritance1;

interface A{
	void X1();
	void X2();
	default void Y() {
		System.out.println("regular Student");
	}
}
interface B{
	void X3();
}
class C implements A ,B{
	@Override
	public void X1() {
		System.out.println("x1 is the child class A");
		
	}
	@Override
	public void X2() {
		System.out.println("x2 is the child class A");
		
	}
	@Override
	public void X3() {
		System.out.println("x3 is the child class B");	
	}	
}

public class Test {

	public static void main(String[] args) {
		A c=new C();
		c.X1();
		c.X2();
		//c.X3();
		B c1=new C();
		c1.X3();

	}

}
