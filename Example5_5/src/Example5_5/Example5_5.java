package Example5_5;
import java.util.*;
public class Example5_5
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[]args)
	{
		
		System.out.print("How many numbers are in your collection?");
		int []numbers=new int[console.nextInt()];
		for(int i=0;i<numbers.length;i++)
		{
			numbers[i]=console.nextInt();
		}
		System.out.println("Before selectionSort, array's order is: ");
		for(int i=0; i<numbers.length;i++)
		{
			System.out.print(numbers[i]+"   ");
		}
		insertionSort(numbers,numbers.length);
		System.out.println("\nAfter selectionSort, array's order is: ");
		for(int i=0; i<numbers.length;i++)
		{
			System.out.print(numbers[i]+"   ");
		}
		console.close();
	}
	public static void insertionSort(int []list, int length)
	{
		int temp;
		int location;
		for(int firstOutOfOrder=1;firstOutOfOrder<length;firstOutOfOrder++)
		{
			if(list[firstOutOfOrder]<list[firstOutOfOrder-1])
			{
				temp=list[firstOutOfOrder];
				location=firstOutOfOrder;
				do
				{
					list[location]=list[location-1];
					location--;
				}
				while(location>0 && list[location-1]>temp);
				list[location]=temp;
			}
		}
	}
}