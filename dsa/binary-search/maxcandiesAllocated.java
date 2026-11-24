
import java.util.Arrays;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[] candies = {2,3};
		int k=3;
		
		Main res = new Main();
		
		int Result = res.candiesAllocated(candies,k);
		System.out.println(Result);
	}
	
	public int candiesAllocated(int[] candies, int k){
	    
	    int low=1;
	    int high= Arrays.stream(candies).max().getAsInt();;
	    int answer=0;
	    
	    
	    while(low<=high){
	        int totalChildren=0;
	        int mid= low+(high-low)/2;
	        
	        for (int i = 0; i < candies.length; i++) {
                totalChildren += candies[i] / mid;
            }
	        
	        
	        if(totalChildren>=k){
	            answer=mid;
	            low=mid+1;
	        }
	        else{
	            high=mid-1;
	        }
	        
	        
	        
	    }
	    
	    
	    return answer;
	}
	
}