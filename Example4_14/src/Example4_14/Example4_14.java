package Example4_14;

public class Example4_14
{

	public static void main(String[] args)
	{
		StringBuffer s=new StringBuffer("Hello");
		System.out.println("String before calling the method: "+s);
		testMethod(s);
		System.out.print("String after calling the method: "+s); //اگه از نوع استرینگ بافر نبود، نمیتونسیم بعد از متد شی تغییر یافته رو تحویل بگیریم
		
	}
	public static void testMethod(StringBuffer pStr)
	{
		System.out.println("in method: pStr before changing it's value: "+pStr);
		pStr.append(" Sunny day");
		System.out.println("in method: pStr after changing it's value: "+pStr);
	}

}
