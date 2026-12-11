package Practice4_1;

public class Rectangle
{
	private double length;
	private double width;
	
	Rectangle(double l, double w)
	{
		setRectangle(l,w);
	}
	
	public double area()
	{
		return length*width;
	}
	public double perimeter()
	{
		return (length+width)*2;
	}
	public void setRectangle(double l,double w)
	{
		length=l;
		width=w;
	}
	public double getRectangleLength()
	{
		return length;
	}
	public double getRectangleWidth()
	{
		return width;
	}
}
