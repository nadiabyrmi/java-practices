package Practice4_2;
import java.util.*;
public class Practice4_2 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args)
	{
		CheckingAccount e1=new CheckingAccount(14050920,1000000000);
		System.out.println("employee1 information's: ");
		e1.showData();
		System.out.println("Account number= "+e1.getno()+"\nAccount balance= "+e1.getbalance()+"\nAccont minimum balance= "+e1.getminimum());
		CheckingAccount e2=new CheckingAccount(14050919,1200000000);
		System.out.println("*******************************************\nemployee2 information's: ");
		e2.showData();
		System.out.println("Account number= "+e2.getno()+"\nAccount balance= "+e2.getbalance()+"\nAccont minimum balance= "+e2.getminimum());
	}

}
