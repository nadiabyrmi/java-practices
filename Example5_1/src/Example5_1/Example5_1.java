package Example5_1;
import java.util.*;
public class Example5_1 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		int number[]=new int[5];
		double sum=0;
		for(int i=0;i<number.length;i++)
		{
			System.out.print("enter number "+(i+1)+" : " );
			number[i]=console.nextInt();
			sum+=number[i];
		}
		System.out.println("sum of all arrays is: "+sum);
		System.out.println("array's in reversed order: ");
		for(int i=number.length-1;i>=0;i--)
		{
			System.out.println("number "+(i+1)+" : "+number[i]);
		}
	}

}
