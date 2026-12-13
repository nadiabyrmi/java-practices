package Practice4_8;
import java.util.*;
public class Practice4_8 
{
	static Scanner console=new Scanner(System.in);
	public static void main(String[] args) 
	{
		double x;
		System.out.print("enter the targeted temperture for your room: ");
		x=console.nextDouble();
		AirConditioner sample1=new AirConditioner(x);
		System.out.println("Room's current temperature is: "+sample1.getTemperature());
		sample1.onoff();
		if(sample1.getOnOff()==true)
		{
			sample1.decreasing();
		}
		System.out.println("the room's temperature is: "+sample1.getTemperature());
	console.close();
	}
	
}
