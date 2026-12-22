package Example5_8;
import java.util.*;
public class Example5_8 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		ArrayListClass myList=new ArrayListClass(10);
		ArrayListClass yourList=new ArrayListClass(10);
		int num;
		System.out.println("Enter "+myList.listSize()+" integers: ");
		num=console.nextInt();
		for(int i=0;i<myList.listSize();i++)
		{	
			myList.insertEnd(num);
		}
		System.out.println();
		System.out.println("Before sorting myList:\n"+myList);
		myList.selectionSort();
		System.out.println("After sorting myList:\n"+myList);
		int indexLargest=myList.indexLargestElement();
		System.out.println("The position of the largest element in myList is: "+indexLargest);
		System.out.println("The largest element in myList is: "+myList.elementAt(indexLargest));
		yourList.makeCopy(myList);
		System.out.println("YourList after copying myList: \n"+yourList);
	}

}
