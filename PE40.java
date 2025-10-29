public class PE40{
	public static void main(String[] args){

	String cham = "0";
	int counter = 1;
	int answer = 1;

	while(cham.length() < 1000002){
		//System.out.println(cham.length() + " - " + counter );
		cham += counter;
		counter += 1;
		
	}

	for(int i = 0; i < 7; i++){
		int pow = (int) Math.pow(10,i);
		char d = cham.charAt(pow);
		answer *= Character.getNumericValue(d);
	} 

	System.out.println(answer);

	}
}