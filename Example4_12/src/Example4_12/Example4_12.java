package Example4_12;
import java.util.*;
public class Example4_12 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		String str1=new String();
		System.out.print("Enter the first string: ");
		str1=console.next();
		System.out.print("Eneter the second string: ");
		String str2=console.next();
		if (str1.compareTo(str2)==0)
		{
			System.out.println("The two string's are equal. ");
		}
		if(str1.compareTo(str2)>0)
		{
			System.out.println("Str1>Str2 .");
		}
		if(str1.compareTo(str2)<0)
		{
			System.out.print("Str1<Str2 .");
		}
	console.close();// it needs to be written in main block
	}
}
