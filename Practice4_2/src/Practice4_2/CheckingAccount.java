package Practice4_2;

public class CheckingAccount
{	
	private int no;
	private double balance;
	private double minimum=200.00;
	
	CheckingAccount(int n, double b)
	{
		setAccount(n,b);
	}
	public void setAccount(int n, double b)
	{
		no=n;
		balance=b;
	}
	public double getminimum()
	{
		return minimum;
	}
	public double getno()
	{
		return no;
	}
	public double getbalance()
	{
		return balance;
	}
	public void showData()
	{
		System.out.println("accont number: "+no+"\naccont balance: "+balance+"\naccount minimum balance: "+minimum+"\n*****************************************************");
	}
}
