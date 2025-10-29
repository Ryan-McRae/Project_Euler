public class PE21{
	public static void main(String[] args){

		int answer = 0;
		
		for(int y = 1; y < 10000; y++){
			int comp = d(y);
			if(isAmi(y,comp)){
				answer+= y + comp;
			}
		}

		System.out.println(answer/2);


	}

	public static int d(int n){
		int sum = 1;
		for(int i = 2; i <= n/2; i ++){
			if(n%i == 0){
				sum += i;
			}
		}
		return(sum);
	}

	public static Boolean isAmi(int a, int b){
		if(a != b){
			if(d(a) == b && d(b) == a){
				return(true);
			}
			else{
				return(false);
			}
		}
		else{
			return(false);
		}
	}


}