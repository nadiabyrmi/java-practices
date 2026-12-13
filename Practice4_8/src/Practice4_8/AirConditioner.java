package Practice4_8;

public class AirConditioner 
{
	private boolean OnOff;
	private double temperature=42.54;
	private Double targetTemperature;
	public AirConditioner(double tt)
	{
		targetTemperature=tt;
	}
	public double getTemperature()
	{
		return temperature;
	}
	public void decreasing()
	{
		while(temperature>targetTemperature)
		{
			temperature--;
		}
	}	
	public void onoff()	
	{
		if(temperature==targetTemperature)
		{
			OnOff=false;
			System.out.println("the air conditioner is off.");
		}
		else 
		{	
			OnOff=true;
			System.out.println("the air conditioner is on.");
		}
	}
	public boolean getOnOff()
	{
		return OnOff;
	}
	
}
