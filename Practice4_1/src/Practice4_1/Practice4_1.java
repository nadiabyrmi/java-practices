package Practice4_1;
import java.util.*;
public class Practice4_1 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		double x,y;
		System.out.println("Enter rectangle's length: ");
		x=console.nextDouble();
		System.out.println("Enter rectangle's width: ");
		y=console.nextDouble();
		Rectangle obj1=new Rectangle(x,y);
		System.out.println("Rectangle's area = "+obj1.area());
		System.out.println("Rectangle's perimeter = "+obj1.perimeter());
		console.close();
	}
}
