package Example5_6;
import java.util.*;
public class Example5_6 
{
	static Scanner console=new Scanner(System.in);
	static final int ARRAY_SIZE=10;
	public static void main(String[] args)
	{
		int [] intList=new int[ARRAY_SIZE];
		int number;
		int index;
		System.out.println("Enter "+ARRAY_SIZE+" integers: ");
		for(index=0;index<ARRAY_SIZE;index++)
		{
			intList[index]=console.nextInt();
		}
		System.out.println();
		System.out.print("enter the number to find: ");
		number=console.nextInt();
		System.out.println();
		index=seqSearch(intList, intList.length, number);
		if(index!=-1)
		{
			System.out.println(number+" is found at position "+index);
		}
		else
			System.out.println(number+" is not in the list. ");
		console.close();
	}
	public static int seqSearch(int []list, int listLength, int searchItem)
	{
		int location=0;
		boolean found=false;
		while(location<listLength && found==false)
		{
			if(list[location]==searchItem)
			{
				found=true;
			}
			else
				location++;
		}
		if(found==false)
		{
			location=-1;
		}
		return location;
	}
}
