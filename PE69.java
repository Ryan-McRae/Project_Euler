public class PE69{
	public static void main(String[] args){
		double max = 0.0;
		int answer = 0;

		for(int n = 2; n < 1000000; n++){
			int phin = 0;
			for(int z = 1; z < n; z++){
				if(RelPri(n,z)){
					phin += 1;
					//System.out.println(n +" rel primes "+z);
				}
			}
			if((double)(n/phin) > max){
				max = (double)(n/phin);
				answer = n;
			}
			//System.out.println("##########");
			//System.out.println(n + " phin = " + phin);
		}

		System.out.print(answer);

	}

	public static Boolean RelPri(int a, int b){
		
		int breaker = 0;
		int[] set = new int[b];

		for(int i = 0; i < b; i++){
			set[i] += i + 1;
		}

		for(int z = 0; z < b; z++){
			if((a%set[z] == 0) && (b%set[z] == 0)){
				breaker+=1;
			}
			if(breaker > 1){
				return(false);
			}
		}
		return(true);
	}
}






























