package Example5_2;
import java.util.*;
public class Exam
{
	private int n;
	public Scanner console=new Scanner(System.in);
	private float[] score;
	public void getExamData()
	{
		System.out.print("Enter number of student's in this term: ");
		n=console.nextInt();
		score=new float[n];
		for(int i=0;i<n;i++)
		{
			System.out.print("student "+(i+1)+" score: ");
			score[i]=console.nextFloat();
		}
	}
	public void showStats()
	{
		System.out.println("Student's\tScores");
		for(int i=0;i<n;i++)
		{
			System.out.println(i+1+"\t\t"+score[i]);
		}
		System.out.println("minimum of scores: "+findMin());
		System.out.println("maximum of scores: "+findMax());
		System.out.println("average of scores: "+computeMean());
		System.out.println("standard deviation of scores: "+computeStandardDev());
			
	}
	public float findMin()
	{
		float minScore=score[0];
		for(int i=1;i<n;i++)
		{
			if(minScore>=score[i])
			{
				minScore=score[i];
			}
		}
		return minScore;
	}
	public float findMax()
	{
		float maxScore=score[0];
		for(int i=1;i<n;i++)
		{
			if(maxScore<=score[i])
			{
				maxScore=score[i];
			}
		}
		return maxScore;
	}
	public double computeMean()
	{
		double sum=0;
		for(int i=0;i<n;i++)
		{
			sum+=score[i];
		}
		double average=0;
		if (n!=0)
		{
			return average=sum/n;
		}
		else
			return average;
	}
	public double computeStandardDev()
	{
		double squareSum=0;
		for(int i=0; i<n;i++)
		{
			squareSum+=(score[i]*score[i]);
		}
		return Math.sqrt((squareSum/n)-(computeMean()*computeMean()));
	}
	

}
