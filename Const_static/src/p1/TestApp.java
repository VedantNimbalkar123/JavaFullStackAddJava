package p1;

class Test
{
	static {
		System.out.println("in static block of test");
	}
	public Test() {
		System.out.println("constructor of Test");
	}
}
class Demo
{  
	static {
		System.out.println("in static block of test");
	}
	public Demo() {
		System.out.println("constructor of Test");
	}
}
public class TestApp {
   static {
	   System.out.println("static block of TestApp");
   }
	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("start of main");
		Demo d1=new Demo();
		Demo d2=new Demo();
		Demo d3=new Demo();
		try {
			Class.forName("p1.Test1");
			Class.forName("p1.Test");
			Class.forName("p1.Test");
			Class.forName("p1.Demo");
		}catch(ClassNotFoundException e) {
			System.out.println("seems class not loaded properly");
			throw e;
		}
		
		
		System.out.println("end of main");
		
		
	}
}
