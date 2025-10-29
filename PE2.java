public class PE2{
	public static void main(String[] args){
		
		int fib1 = 1;
		int fib2 = 2;

		int fibn = 0;

		int sum = 2;

		while(fibn < 4000000){
			fibn = fib1 + fib2;
			if(fibn%2 == 0){
				sum += fibn;
			}

			fib1 = fib2;
			fib2 = fibn;

		}

		System.out.print(sum);
	}
}