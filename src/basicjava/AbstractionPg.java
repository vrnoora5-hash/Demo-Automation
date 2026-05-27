package basicjava;
abstract class Cars{
	abstract public void speedLimit();
	public void mileage()
	{
		System.out.println("Cars Mileage");
	}
}
class BMW extends Cars
{

	@Override
	public void speedLimit() {
		System.out.println("BMW speed limit");
		
	}
	}
class Audi extends Cars
{

	@Override
	public void speedLimit() {
		System.out.println("Audi speed limit");
		
	}
	}

public class AbstractionPg {

	public static void main(String[] args) {
		BMW ob=new BMW();
		ob.mileage();
		ob.speedLimit();
		Audi ob1=new Audi();
		ob1.mileage();
		ob1.speedLimit();
		

	}

}
