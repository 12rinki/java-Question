package oops;

public class Method {

	public static void main(String[] args) {

		//greet();
		int avargeFromfun = avarage(4,6);
		int doubleAvg = avargeFromfun *2;
		System.out.println(doubleAvg);
		
		System.out.println("hii");
		//avarage(2,7); 
	}
	
	static void greet() {
		System.out.println("hii ");
	}
	
	public static int  avarage(int a,int b) {
		int avg=(a+b)/2;
		//System.out.println("the avarage no: " +avg);
		
		return avg;
	}

}
