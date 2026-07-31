package Encapsulation;

public class Test {

	public static void main(String[] args) {
		
		Encapsulation e = new Encapsulation();
		e.setid(10511088);
		e.setname("venkatesh");
		e.setaddress("vadapalem");
		e.setemail("venkatesh@gmail.com");
		e.setstreet("kondaraju");
		e.setsalary(100000.00);
		
		System.out.println(e.getid()+" "+e.getname()+" "+e.getstreet()+" "+e.getaddress()+" "+e.getemail()+" "+e.getsalary());
	}
}
