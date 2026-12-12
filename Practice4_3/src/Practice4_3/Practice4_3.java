package Practice4_3;
import java.util.*;
public class Practice4_3 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		int y1,m1,d1;
		System.out.print("Enter the summer date :(year month day)");
		y1=console.nextInt();
		m1=console.nextInt();
		d1=console.nextInt();
		int y2,m2,d2;
		System.out.print("Enter the today's date to calculate period:(year month day)");
		y2=console.nextInt();
		m2=console.nextInt();
		d2=console.nextInt();
		int day,month,year;
		day=d1-d2;
		if(day<0)
		{
			if(m1>=7)
			{
				day=(d1+30)-d2;
				m1--;
			}
			else
			{
				day=(d1+31)-d2;
				m1--;
			}
		}
		month=m1-m2;
		if(month<0)
		{
			y1--;
			m1+=12;
			month=m1-m2;
		}
		year=y1-y2;
		System.out.println("the distance is: "+year+" years, "+month+" month, "+day+" day.");
		System.out.println("the totoal distance is: "+(year*365+month*30+day)+"day's.");
	}
}
