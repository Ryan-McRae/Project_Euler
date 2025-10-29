public class PE6{
	public static void main(String[] args){
		System.out.println(squaresum(100) - sumsquares(100));


	}

	public static int squaresum(int n){
		int sum = 0;
		for(int i = 1; i <n+1; i++){
			sum+=i;
		}
		return(sum*sum);
	}

	public static int sumsquares(int n){
		int top = n * (n+1) * ((2*n) +1);
		return(top/6);

	}
}