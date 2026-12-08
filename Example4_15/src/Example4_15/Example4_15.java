package Example4_15;
import java.util.*;
public class Example4_15 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{		
		System.out.print("enter your string to get it formatted in three styles: ");
		String input=console.nextLine();
		System.out.print("enter the width: ");
		int width=console.nextInt();
		StringFormatter s=new StringFormatter(input,width);
		//now we're calling method's on s
		s.leftAdjust();
		s.rightAdjust();
		s.centerAdjust();
		console.close();
	}

}
