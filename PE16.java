public class PE16{
	public static void main(String[] args){
		double pow = Math.pow(2,16);

		int sum = 0;

		String strpow = Double.toString(pow);
		int leng = strpow.length();

		char[] nums = {'0','1','2','3','4','5','6','7','8','9'};

		for(int i = 0; i < leng; i++){
			char n = strpow.charAt(i);
			System.out.println(n);
			for(int z = 0; z < 10; z++){
				if(nums[z] == n){
					sum += z;
				}
			}
		}
		System.out.println(sum);


	}
}