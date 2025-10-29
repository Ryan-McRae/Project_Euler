public class PE25{
	public static void main(String[] args){

		int n = 2;
		int len = 0;
		double fib_1 = 1.0;
		double fib_2 = 1.0;

		while(len < 1000){
			double fib_n = fib_1 + fib_2;
			fib_1 = fib_2;
			fib_2 = fib_n;
			len = LenOfInt(fib_n);
			n+=1;
		}
		System.out.println(n);


	}

	public static int LenOfInt(double z){

		String s = Double.toString(z);
		return(s.length());

	}

}
