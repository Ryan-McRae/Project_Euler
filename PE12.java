public class PE12{
	public static void main(String args[]){

		
		int o = 1;
		while(numDivs(Tri(o)) < 500){
			//System.out.println(o +" - " + numDivs(Tri(o)));
			o += 1;
		}

		System.out.println(Tri(o));

	}

	public static int numDivs(int t){
		int nums = 1;
		for(int i = 1; i < (t/2) + 1; i++){
			if(t%i == 0){
				nums +=1;
			}
		}
		return(nums);

	}

	public static int Tri(int n){
		int triangle = (n*(n+1))/2;
		return(triangle);

	}


}