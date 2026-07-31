package Polymorphism;

public class Ram {
	public void animal() {
		System.out.println("animals make sounds");
	}
	public class Lion extends Ram{
		@Override
		public void animal() {
			System.out.println("Lion is the king of jangal");
		}
	}
	public class Tiger extends Ram{
		@Override
		public void animal() {
			System.out.println("Tiger is the fastest runner");
		}
	}
	public class Elephant extends Ram{
		@Override
		public void animal() {
			System.out.println("Elephant is the largest weight");
		}
	}
	public class Zerafhi extends Ram {
		@Override
		public void animal() {
			System.out.println("Zerafhi is the longest neck");
		}
	}
}
