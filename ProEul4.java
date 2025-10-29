public class ProEul4{


	public static void main(String[] args){
		int ans = 0;

		for (int y = 100; y <1000; y ++){
			for (int x = 100; x <1000; x++){
				if(isPali(x*y) && (x*y > ans)){
					ans = x*y;
				}
			}
		}
		System.out.println(ans);
		
	}



	public static Boolean isPali(int n){
		int forward = n;
		int l = Integer.toString(n).length();

		String backwardS = ""; 
		for(int i = l - 1; i > -1; i--){
			backwardS += Integer.toString(n).charAt(i);
		}
		int backward = Integer.parseInt(backwardS);
		if(backward == forward){
			return true;
		}
		else{
			return false;
		}

	}
}
