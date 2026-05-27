package basicjava;
interface Bike
{
	public void acceleration();
	public void speed();
}
interface Vehicle
{
	public void mileage();
}

class Splendor implements Bike,Vehicle{

	@Override
	public void mileage() {
		System.out.println("Bike mileage: 45 km/hr");
		
	}

	@Override
	public void acceleration() {
		System.out.println("Acceleration:60 km/hr");
		
	}

	@Override
	public void speed() {
		System.out.println("Speed :60 km/hr");
		
	}
	
}


public class InterfacePg {
	
	
	public static void main(String[] args) {
		Splendor ob=new Splendor();
		ob.acceleration();
		ob.speed();
		ob.mileage();
		
		

	}

}
