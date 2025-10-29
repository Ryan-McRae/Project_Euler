public class PE5{
	public static void main(String[] args){

		int n = 3000;

		while(true){
			int full = 0;
			for(int i = 1; i < 21; i ++){
				if(n%i == 0){
					full += 1;
				}
				else{
					break;
				}
			}
			if(full == 20){
				break;
			}

			n += 1;
			
		}
		System.out.println(n);

	}
}