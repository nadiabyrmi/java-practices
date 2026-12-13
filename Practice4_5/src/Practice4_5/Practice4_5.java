package Practice4_5;
import java.util.*;
public class Practice4_5 
{
	static Scanner console=new Scanner(System.in); 
	public static void main(String[] args) 
	{
		int count;
		System.out.print("how many student's we have this year? ");
		count=console.nextInt();
		console.nextLine(); //to cleaning the buffer! 
		for (int i=1; i<=count;i++)
		{
		String name;
		System.out.print("enter student "+i+"'s name: ");
		name=console.nextLine();
		Student s=new Student();
		s.studentGrades();
		System.out.print(name+"'s");
		s.averageScore();
		}
	}

}
