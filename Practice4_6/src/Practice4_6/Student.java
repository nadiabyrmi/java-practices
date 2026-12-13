package Practice4_6;
import java.util.*;
public class Student 
{
	Scanner console=new Scanner(System.in);
	private String studentNum="40571";
	private int enteranceDate=14050701;
	private double average;
	private String major;
	private String name;
	private String sex;
	
	public void setStudentNum(String n)
	{
		studentNum+=n;
	}
	public void setAverage(double a)
	{
		average=a;
	}
	public void setMajor(String s)
	{
		major=s;
	}
	public void setName(String n)
	{
		name=n;
	}
	public void setSex(boolean s)
	{
		if (s==false)
		{
			sex="female";
		}
		else
			sex="male";
	}
	
	public void showInfo()
	{
		System.out.print("name: "+name+"\nsex: "+sex+"\nstudent number: "+
	studentNum+"\nenterance date: "+enteranceDate+"\nmajor: "+major+"\naverage: "+average);
	}
}
