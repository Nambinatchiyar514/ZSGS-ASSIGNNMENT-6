import arithmetic.Calculation;
import stringutils.TwoString;
import travel.booking.Booking;
import travel.user.User;
/*Day-6 Assignment Questions: 
1. Illustrate the concept-Encapsulation with the Payment Gateway System.[The class should encapsulate private data members such as transaction ID, payer name, payee name, amount, payment method, and transaction status. Provide appropriate public getter and setter methods to access and modify these details securely. Also include a method to display the transaction summary.] 
‌ 
2. Create a Java application that demonstrates the use of user-defined packages by organising classes based on their functionality: 
--- arithmetic: This package should include a class that defines methods to perform the following operations on two numbers: 
a. Addition 
b. Subtraction 
c. Multiplication 
d. Division 
e. Modulo 
--- stringutils: This package should include a class that defines methods for: 
a. Concatenating two strings 
b. Reversing a string 
c. Finding the length of a string 
In your main class (outside those packages), import the above packages and demonstrate the usage of all the methods. 
‌ 
3. Design a class``Employee with private data members: employee ID, name, designation, department, and monthly salary. Use proper getter and setter methods to access and update these fields. Add a method to calculate and return the annual salary of the employee. 
‌ 
4. Design a travel booking system using two packages:`travel.booking – includes a class``Ticket with ticket ID, destination, and fare.`travel.user – includes a class``User with user details and a method to book a ticket. 
Illustrate accessing ticket data from within the user class. 
‌ 
5. Design a class named`BankAccount that uses the concept of encapsulation. The class should have the following private data members: account number, account holder name, and balance. Provide public getter and setter methods to access and modify these fields. Also, include a method to deposit and withdraw amount ensuring that the balance cannot go negative.*/

// 1. Illustrate the concept-Encapsulation with the Payment Gateway System.[The class should encapsulate private data members such as transaction ID, payer name, payee name, amount, payment method, and transaction status. Provide appropriate public getter and setter methods to access and modify these details securely. Also include a method to display the transaction summary.] 

class Bank {
	private int transactionId ;
	private String payerName ;
	private String payeeName ;
	private double amount ;
	private String paymentMethod ;
	private String transactionStatus;

public Bank (int transactionId , String payerName,String payeeName,double amount,String paymentMethod,String transactionStatus){
	this.transactionId = transactionId;
	this.payerName= payerName;
	this.payeeName= payeeName;
	this.amount=amount;
	this.paymentMethod=paymentMethod;
	this.transactionStatus=transactionStatus;
}
public int getTransactionId(){
	return transactionId;
}
public void  setTransactionId(int TransactionId){
	this.transactionId = transactionId;
}
public String getpayerName(){
	return payerName;
}
public void  setpayerName(String PayerName){
 this.payerName= payerName;
}
public String getPayeeName(){
	return payeeName;
}
public void  setPayeeName(String PayeeName){
	this.payeeName=payeeName;
}
public double getAmount(){
	return amount;
}
public void  setamount(double amount){
	this.amount=amount;
}
public String getpaymentMethod(){
	return paymentMethod;
}
public void setpaymentMethod(String PaymentMethod){
	this.paymentMethod=PaymentMethod;
}
public String gettransactionStatus(){
	return transactionStatus;
}
public void settransactionStatus(String transactionStatus){
	this.transactionStatus =transactionStatus;
}
public void display(){
	System.out.println("summary of transaction");
	System.out.println("transactionID ; " + transactionId);
	System.out.println("payerName ; "+payerName);
	System.out.println("payeeName ; "+payeeName);
	System.out.println("Amount; "+ amount);
	System.out.println("PaymentMethod; "+paymentMethod);
    System.out.println("transactionStatus; "+transactionStatus);
}
}
public class day6{
	public static void main(String[] args){
		Bank money = new Bank(52,"nandhini","laks",10000,"UPI","SUCEESFULL");
		
		money.display();
}
}
// output 
/*summary of transaction
transactionID ; 52
payerName ; nandhini
payeeName ; laks
Amount; 10000.0
PaymentMethod; UPI
transactionStatus; SUCEESFULL*/

/*2. Create a Java application that demonstrates the use of user-defined packages by organising classes based on their functionality: 
--- arithmetic: This package should include a class that defines methods to perform the following operations on two numbers: 
a. Addition 
b. Subtraction 
c. Multiplication 
d. Division 
e. Modulo 
--- stringutils: This package should include a class that defines methods for: 
a. Concatenating two strings 
b. Reversing a string 
c. Finding the length of a string 
In your main class (outside those packages), import the above packages and demonstrate the usage of all the methods. */

class Functionality{
	public static void main(String [] args){
		Calculation cal = new Calculation();
		  int x = 10;
		  int y = 15;
		  System.out.println("Addition " + cal.add(x,y));
		  System.out.println("subraction " + cal.sub(x,y));
		  System.out.println("multification " + cal.multi(x,y));
		  System.out.println("divide " + cal.divi(x,y));
		  System.out.println("module " + cal.mod(x,y));
		  
		  System.out.println("--------------------------------------");
		  
		  
		  TwoString s = new TwoString();
		  String s1 = " nandhini";
		  String s2 = " laks";
		  String str = "jeya";
		  String St = "sindhu";
		  
		  System.out.println("Concatenating two strings;"+s. concatenting(s1,s2));
		  System.out.println("Reversing a string ; "+ s.reversing(str));
		  System.out.println("Finding the length of a string ; " + s.lengthStr(St));
	}
}
// output 
	
/*Addition 25
subraction -5
multification 150
divide 0
module 10
--------------------------------------
Concatenating two strings; nandhini laks
Reversing a string ;  ayej
Finding the length of a string ; 6*/

//3. Design a class``Employee with private data members: employee ID, name, designation, department, and monthly salary. Use proper getter and setter methods to access and update these fields. Add a method to calculate and return the annual salary of the employee. 

class Employee{
   private int employeeId;
   private String name;
   private String designation;
   private String department;
   private double monthlySalary;

public Employee(int employeeId,String name,String designation,String department,double monthlySalary){
	this.employeeId= employeeId;
	this.name= name;
	this.designation=designation;
	this.department=department;
	this.monthlySalary=monthlySalary;
	
}
public int getEmployeeId(){
	return employeeId;
}
public void setEmployeeId(int employeeId){
	this.employeeId=employeeId;
}
public String getName(){
	return name;
}
public void setName(String name ){
	this.name=name;
}
public String getDesignation(){
	return designation;
}
public void setDesignation(String designation){
	this.designation=designation;
}
public String getDepartmennt(){
	return department;
}  
public void setDepartment( String department){
	this.department=department;
}
public double getMonthlySalary(){
	return monthlySalary;
}   
public void setMonthlySalary(double monthlySalary){
	this.monthlySalary = monthlySalary;
}
public double getAnnuvalSalary(){
	return monthlySalary * 12;
}
public void display(){
	System.out.println("employeeId  "+ employeeId);
	System.out.println("name "+ name );
	System.out.println("designation " + designation);
	System.out.println("department " + department);
	System.out.println("monthlySalary " + monthlySalary);
	System.out.println(" annuval salary "+ getAnnuvalSalary());
} 
}
class Main{
	public static void main(String [] args){
		Employee detail = new Employee( 55,"nandhini","developer","tech",100000 );
		detail.display();
	}
}
//output
/*employeeId  55
name nandhini
designation developer
department tech
monthlySalary 100000.0
 annuval salary 1200000.0*/
 
/*4. Design a travel booking system using two packages:`travel.booking – includes a class``Ticket with ticket ID, destination, and fare.`
travel.user – includes a class``User with user details and a method to book a ticket. 
Illustrate accessing ticket data from within the user class. */
// Booking,User 
 class TravelBooking{
	 public static void main(String [] agrs){
		Booking ticketdetail = new Booking("56638", "ooty",2536.00);
		ticketdetail.display();
		User detail = new User("laks " , 25 , "female");
		detail.display();
	}
 }
 // OUTPUT 
 /*Ticket ID : 56638
Destination : ooty
Fare : 2536.0
Name ; laks
Age ; 25
Gender ; female*/
  
/*5.Design a class named`BankAccount that uses the concept of encapsulation. The class should have the following private data members: account number, 
account holder name, and balance. Provide public getter and setter methods to access and modify these fields. Also, include a method to deposit and withdraw
 amount ensuring that the balance cannot go negative.*/
 
 class BankAccount{
	 private long accountNumber;
	 private String accountHoldName;
	 private double balance ;
	 
    public long getAccountNumber(){
	 return accountNumber;
    }
    public void setAccountNumber(long accountNumber){
	 this.accountNumber = accountNumber;
	}
    public String getAccountHoldName(){
	 return accountHoldName;
    }
    public void setAccountHoldName(String accountHoldName){
	 this.accountHoldName = accountHoldName;
    }
    public double getBalance(){
	 return balance;
    }
    public void setBalance(double balance){
	    this.balance = balance;
    }
	public void DepositAmount(double balance){
		this.balance += balance;
		System.out.println("deposit balance : "+ this.balance);
	}
	public void WithdraAmount(double balance){
		this.balance -= balance;
		System.out.println("withdrawbalance : "+this.balance);
	}
	public void display(){
		System.out.println(" Accountnumber ; "+ accountNumber);
		System.out.println("AccountHoldnName ; "+ accountHoldName);
		System.out.println(" balance ; "+ balance);
	}
 }
class BankDetail{
	public static void main(String [] args){
	   BankAccount bank = new BankAccount();
	    bank.setAccountNumber(567894287);
	    bank.setAccountHoldName("NANDHINI");
	    bank.setBalance(50000.00);
	    bank.DepositAmount(20000.00);
	    bank.WithdraAmount(10000.00);
	    bank.display();
    }
}
 // output 
 /*deposit balance : 70000.0
withdrawbalance : 60000.0
 Accountnumber ; 567894287
AccountHoldnName ; NANDHINI
 balance ; 60000.0 */