package Example4_10;

public class Example4_10
{

	public static void main(String[] args)
	{
		Change c=new Change();
		int a=100;
		int b=200;
		c.setXY(a,b);
		System.out.println("Before changing the numbers: ");
		c.show();
		ChangeMethod(c);
		System.out.println("After changing the numbers: ");
		c.show();
	}
	public static void ChangeMethod(Change c) //sending c as an object to parameter
	{
		c.switchNumbers();
	}
}
