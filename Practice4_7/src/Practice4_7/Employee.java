package Practice4_7;

public class Employee 
{
	private String name;
	private double salary;
	private int insuranceRate;
	private int tax;
	
	
	public Employee(String n, double s)
	{
		name=n;
		salary=s;
	}
	public void setFinance(int i, int t)
	{
		insuranceRate=i;
		tax=t;
	}
	public void calculate()
	{
		double reductions;
		double netIncome;
		reductions=((salary*tax)/100)+((salary*insuranceRate)/100);
		netIncome=salary-reductions;
		System.out.println("employee's income is: "+salary);
		System.out.println("employee's net income is: "+netIncome);
		System.out.println("employee's reduction's is: "+reductions);
	}
}
