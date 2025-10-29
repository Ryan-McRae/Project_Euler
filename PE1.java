public class PE1{
	public static void main(String[] args){

		int sum =0;

		for(int z = 1; z <1000; z+=1){
			if((z%3 == 0) || (z%5 == 0)){
				sum += z;
			}
		}

		System.out.println(sum);

	}
}