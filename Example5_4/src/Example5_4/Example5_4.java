package Example5_4;
import java.util.*;
public class Example5_4 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args)
	{
		int [] grades=new int[10];
		System.out.println("enter 10 integer grades: ");
		for(int i=0;i<grades.length;i++)
		{
			grades[i]=console.nextInt();
		}
		SelectionSort(grades, grades.length);
		System.out.println("after sorting, the list element's are: ");
		for (int i=0;i<grades.length;i++)
		{
			System.out.print(grades[i]+"   ");
		}
		System.out.println();
	}		

	public static void SelectionSort(int []list, int listLength)
	{
		int temp;
		int smallestIndex;
		int minIndex;
		for(int index=0;index<listLength;index++)
		{
			smallestIndex=index; //فرض میگیریم که اولین آرایه همان کوچکترین آرایه ست
			for(minIndex=index+1;minIndex<listLength;minIndex++) //از خونه ی یکی بزرگتر از قبلی شروع به بررسی میکنیم
			{
				if(list[smallestIndex]>list[minIndex])
				{
					smallestIndex=minIndex; //اگه کوچکتر باشه، اندیس جمله کوچترو میدیم به اندیس اولین خانه
				}
			}
			temp=list[smallestIndex]; //اگه تا آخرش، داخل آرایه ها اوکی باشه، چیزی جاش عوض نمیشه اینجا چرا که ماهمون اول نوشتیم اسمالست ایندکس برابر ایندکسه
			list[smallestIndex]=list[index];
			list[index]=temp;
		}
	}
}
