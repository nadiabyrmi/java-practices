package Example4_11;

public class Change 
{
	private int x;
	private int y;
	public void setXY(int a, int b)
	{
		this.x=a;
		this.y=b;
	}
	public void show()
	{
		System.out.println("x = "+x+" ,y = "+y);
	}
	public void switchNumbers()
	{
		int temp;
		temp=x;
		x=y;
		y=temp;
	}

}
