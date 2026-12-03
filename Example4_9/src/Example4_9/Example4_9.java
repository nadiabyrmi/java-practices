package Example4_9;
import EmployeePackage.Employee; //importing class employee from EmployeePackage
public class Example4_9 
{

	public static void main(String[] args) 
	{
		Employee e1=new Employee(100,1000000);
		Employee e2=new Employee(200,1500000);
		e1.display();
		e2.display();
	}

}
