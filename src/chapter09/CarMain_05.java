package chapter09;

public class CarMain_05 {

	public static void method(Car c) {
		c.run();
	}
	
	public static void main(String[] args) {
		
		AICar mycar = new AICar();
		mycar.startCar();
		mycar.drive();
		System.out.println("---------------");
		
		
		method(new AICar());
		System.out.println();
		method(new ManualCar());

	}

}
