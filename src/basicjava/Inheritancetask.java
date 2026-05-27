package basicjava;
class BasicAnimal
 	{
	public void eatMethod()
	{
		System.out.println(" Animals eat");
	}
	public void sleepMethod()
	{
		System.out.println("Animals sleep");
	}
	}
class Monkey extends BasicAnimal
	{
	public void jumpMethod()
	{
		System.out.println("Monkey Jumps");
	}
	public void biteMethod()
	{
		System.out.println("Monkey bites");
	}
	
	}
class Human extends Monkey
	{
	public void speakMethod()
	{
		System.out.println("Humans speak");
	}
	}


public class Inheritancetask {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.biteMethod();
		ob.eatMethod();
		ob.jumpMethod();
		ob.sleepMethod();
		ob.speakMethod();

	}

}
