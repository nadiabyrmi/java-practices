package Practice4_5;
import java.util.*;
public class Student
{
	public Scanner console=new Scanner(System.in);
	private double math;
	private double litreture;
	private double science;
	private double religious;
	
	public void setMath(double m)
	{
		math=m;
	}
	public void setLitreture(double l)
	{
		litreture=l;
	}
	public void setScience(double s)
	{
		science=s;
	}
	public void setReligious(double r)
	{
		religious=r;
	}
	public void studentGrades()
	{
		System.out.println("enter student's grade by the order below: ");
		System.out.print("math: ");
		setMath(console.nextDouble());
		System.out.print("\nliterature: ");
		setLitreture(console.nextDouble());
		System.out.print("\nscience: ");
		setScience(console.nextDouble());
		System.out.print("\nreligious :");
		setReligious(console.nextDouble());
	}
	public void averageScore()
	{
		double average=(math+science+litreture+religious)/4;
		System.out.println("total score: "+average+"\n************************************");
	}
}
