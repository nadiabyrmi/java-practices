package Practice4_4;
import java.util.*;
public class Practice4_4 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		int count;
		System.out.print("how many numbers do you need?");
		count=console.nextInt();
		double sum=0, sumSquares=0,sumCubes=0;
		for(int i=1;i<=count;i++)
		{
			System.out.print("enter number "+i+" :");
			double num=console.nextDouble();
			sum+=num;
			sumSquares+=(num*num);
			sumCubes+=(num*num*num);
		}
		System.out.println("total sum = "+sum+"\nsum of squares = "+sumSquares+"\nsum of cubes = "+sumCubes);
	}

}
