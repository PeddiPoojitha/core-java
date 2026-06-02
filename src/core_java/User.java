package core_java;

public class User  {
	int id;
	String name;
	String username;
	String password;
	String contact;
	double balance;
	public User(int id, String name, String username, String password, String contact, double balance) {
		super();
		this.id = id;
		this.name = name;
		this.username = username;
		this.password = password;
		this.contact = contact;
		this.balance = balance;
	}
	public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
    	    balance+=amount;
    }
    public boolean withdraw(double amount) {
    	     if(amount<=balance) {
     	    	    balance-=amount;
     	    	    return true;
    	     }
    	     return false;
    }
    public void Display() {
    	  System.out.println("id:"+id);
    	  System.out.println("name:"+name);
    	  System.out.println("username:"+username);
    	  System.out.println("contact:"+contact);
    	  System.out.println("balance:"+balance);
    }
	public void setName(String name2) {
		this.name=name2;
		
	}
	

}
