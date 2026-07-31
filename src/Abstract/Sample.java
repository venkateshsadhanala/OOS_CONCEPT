package Abstract;

public abstract class Sample {

	public abstract void start();
	
	public void stop() {
		System.out.println("This is a stop method in abstract class and methos");
	}
}

class Example extends Sample{
	public void start() {
		System.out.println("This is a start method in abstract class and method");
	}
}
