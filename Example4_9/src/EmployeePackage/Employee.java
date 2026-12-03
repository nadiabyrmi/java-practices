package EmployeePackage;

public class Employee 
{
	private int no;
	private int salary;
	private EmployeeDate entryDate=new EmployeeDate();
	
	public Employee(int num, int sal) //constructive method
	{
		setEmployee(num,sal);
	}
	public void setEmployee(int num,int sal) 
	{
		this.no=num;
		this.salary=sal;
	}
	public void display()
	{
		System.out.println("Employee no = "+no+", salary = "+salary);
		System.out.print("Date of hire is = ");
		System.out.println(entryDate.month+"/"+entryDate.day+"/"+entryDate.year);
		System.out.println("***************************************************");
	}
	

}
