package Example4_13;
public class Example4_13 
{
	public static void main(String[] args) 
	{
		String str=new String("Computer science is a dynamic science.");
		String substr=new String("science");
		int count;
		
		count=countSpaces(str);
		System.out.println("String is: "+str);
		System.out.println("number of balank's is: "+count);
		System.out.println("****************");
		
		count=substringCount(str, substr); //searching for substr in str string;
		System.out.println("String is: "+str);
		System.out.println("substring is: "+substr);
		System.out.println("substring iterate's "+count+" time's in str.");
		System.out.println("*****************");
		
		String newStr=new String("Hello");
		System.out.println("newstr befor calling the method: "+newStr);
		testMethod(newStr);
		System.out.println("newstr afetr calling the method: "+newStr);
	}
	public static int countSpaces(String s)
		{
			int count=0;
			int index=s.indexOf(' '); // character,numbers and strings are allowed as a parameter
			while(index>=0)
			{
				count++;
				index=s.indexOf(' ', index+1);
			}
			return count;
		}
	public static int substringCount(String s, String substring)
	{
		int count=0;
		int index=s.indexOf(substring); //فراخوانی متد indexOf روی پارامتر مجازی در متد که بیادروش این متد اعمال بشه که دنبال یه چیز مشخصی بگرده.
		while(index>=0) //اگر پیدا نمیشد تو بار اول جستجو مفدار منفی یک رو بر میگردوند و دیگه وارد چرخه while نمیشد.
		{
			count++; //کانت رو اولین دستور گذاشتیم چونکه اگر تو جستجوی اولیه چیزی پیدا کرده بود باید یکبار مقدارکانت افزایش پیدا میکرد
			index=s.indexOf(substring,index+1);
		}
		return count;
	}
	public static void testMethod(String pStr)
	{
		System.out.println("in method : pStr before changing it's value: "+pStr);
		pStr="Sunny Day";
		System.out.println("in method : pStr after changing it's value: "+pStr);
	}
}
