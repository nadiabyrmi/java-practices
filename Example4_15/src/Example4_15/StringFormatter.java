package Example4_15;

public class StringFormatter 
{
	private String str;
	private int width;
	
	StringFormatter(String s,int w)
	{
		str=s;
		width=w;
	}
	public void leftAdjust()
	{
		if(str.length()>=width)
		{
			System.out.println("Left adjusted mode: "+str);
		}
		else //(length<width)
		{
			System.out.println("left adjusted mode: "+space(width-str.length()).insert(0,str).toString());
		}
		
	}
	///////////////////////////////////////////////////////////////////
	public void rightAdjust()
	{
		if(str.length()>=width)
		{
			System.out.println("right adjusted mode: "+str);
		}
		else
		{
			System.out.println("right adjusted mode: "+space(width-str.length()).append(str).toString());
		}
	}
	public void centerAdjust()
	{
		if(str.length()>=width)
		{
			System.out.println("center adjusted mode: "+str);
		}
		else                
		{
			System.out.println("center adjusted mode: "+ space((width-str.length())/2).append(str).append(space((width-str.length())/2).toString())); 
		}
	}
	private StringBuffer space(int length)
	{
		
		StringBuffer space=new StringBuffer();
		for(int i=1;i<=length;i++)
		{
			space.append(' ');
		}
		return space;
	}

}
