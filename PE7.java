public class PE7{
	public static void main(String[] args){

		int prime = 0;
		int n = -1;

		while(true){
			if(prime == 10001){
				break;
			}
			n+=1;
			int divisor = 0;
			for(int i = 1; i <= n; i++){
				//System.out.println(n + " - " + i + "  =  " + (n%i));
				if(n%i == 0){
					divisor += 1;
				}
			}
			//System.out.println(divisor);
			//System.out.println("########");
			if(divisor == 2){
				prime+=1;
			}
			
		}

		System.out.println(n);
	}
}