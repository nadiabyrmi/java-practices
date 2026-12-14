package Example5_3;
public class Example5_3 
{
	public static void main(String[] args) 
	{
		int[] x= {5,10,15,20};
		System.out.println("In main method: ");
		for(int i=0;i<x.length;i++)
		{
			System.out.print("x["+(i+1)+"] = "+x[i]+"\t");
		}
		System.out.println("\n************************************");
		testTrans(x);
		System.out.println("\n************************************");
		System.out.println("back from testTrans method to method main: ");
		for(int i=0;i<x.length;i++)
		{
			System.out.print("x["+(i+1)+"] = "+x[i]+"\t");
		}
		

	}
	public static void testTrans(int x[])
	{
		for(int i=0;i<x.length;i++)
		{
			x[i]*=x[i];
		}
		System.out.println("in testTrans method after change: ");
		for(int i=0; i<x.length;i++)
		{
			System.out.print("x["+(i+1)+"] = "+x[i]+"\t");
		}
	}
}
