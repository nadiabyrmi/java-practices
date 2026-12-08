package Example4_16;
import java.lang.Character;
public class Example4_16 
{

	public static void main(String[] args) 
	{
		integerMethod();
		System.out.println("***********************************");
		characterMethod();
	}
	public static void integerMethod()
	{
		int x,y;
		Integer num1, num2; //Integer num1=new Integer()
		num1=8; //autoboxing
		num2=16;
		System.out.println("num1= "+num1+", num2= "+num2);
		x=2*num1+num2; //auto-unboxing
		y=num1+num2;
		System.out.println("x= "+x+", y= "+y);
		String s=new String("12");
		x=Integer.parseInt(s); //x=12
		s=s+num1.toString()+num2.toString(); // 12+num1+num2 String adding
		System.out.println("convert int to String and concatenate: "+s);
	}
	///////////////////////////////////
	public static void characterMethod()
	{
		System.out.println("uppercase('a')= "+Character.toUpperCase('a'));
		System.out.println("isletter('a')= "+Character.isLetter('a'));
		System.out.println("isuppercase('b)= "+Character.isUpperCase('b'));
		System.out.println("isspaceChar(' ')= "+Character.isSpaceChar(' '));
	}
}
