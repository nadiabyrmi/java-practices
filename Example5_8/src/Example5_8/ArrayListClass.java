package Example5_8;
public class ArrayListClass 
{
	int[]list;
	int numOfElements;//length of  the array, except that all of arrays in full  in this  variable
	/////////////////////////////////
	public ArrayListClass()
	{
		list=new int[5];
		numOfElements=0;
	}
	public ArrayListClass(int arraySize)
	{
		list=new int[arraySize];
		numOfElements=0;
	}
	//******************************
	public int listSize()
	{
		return list.length;
	}
	public void insertEnd(int element) //adding element's at the end of the list
	{
		if(numOfElements<list.length)
		{
			list[numOfElements]=element; //numofelement's start's from 0; sth like index 
			numOfElements++;
		}
		else System.out.println("Cannot insert because the list is full");
	}
	public int elementAt(int index)
	{
		return list[index];
	}
	public String toString()
	{
		String str=new String("[");
		for(int index=0;index<numOfElements-1;index++)
		{
			str=str+list[index]+",";
		}
		if(numOfElements>0)
		{
			str=str+list[numOfElements-1]+"]";
		}
		else
			str=str+']';
		return str;
	}
	public int sumArray()
	{
		int sum=0;
		for(int index=0;index<numOfElements-1;index++)
		{
			sum+=list[index];
		}
		return sum;
	}
	public int indexLargestElement()
	{
		int maxIndex=0;
		for(int index=1;index<numOfElements;index++)
		{
			if(list[maxIndex]<list[index])
			{
				maxIndex=index;
			}
		}
		return maxIndex;
	}
	public void  makeCopy(ArrayListClass otherList)
	{
		numOfElements=otherList.numOfElements;
		for(int index=0;index<otherList.numOfElements;index++)
		{
			list[index]=otherList.list[index];
		}
	}
	public void selectionSort()
	{
		int temp;
		int smallestIndex;
		int minIndex;
		for(int index=0;index<numOfElements;index++)
		{
			smallestIndex=index;
			for(minIndex=index+1;minIndex<numOfElements;minIndex++)
			{
				if(list[smallestIndex]>list[minIndex])
				{
					smallestIndex=minIndex;
				}
			}
			temp=list[smallestIndex];
			list[smallestIndex]=list[index];
			list[index]=temp;
		}
	}
}