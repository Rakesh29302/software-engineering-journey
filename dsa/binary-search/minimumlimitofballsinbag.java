import java.util.Arrays;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[] nums = {2,4,8,2};
        int maxOperations = 4;
		Main res = new Main();
		
		int result = res.ballstoBag(nums, maxOperations);
		System.out.println(result);
		
	}
	
	
	public int ballstoBag(int[] nums, int maxOperations){
	    int low=1;
	    int high= Arrays.stream(nums).max().getAsInt();
	    int answer=-1;
	    while(low<=high){
	        int mid=low+(high-low)/2;
	        
	        boolean possible=isPossble(nums,maxOperations,mid);
	        if(possible==true){
	            high=mid-1;
	            answer=mid;
	        }
	        else{
	            low=mid+1;
	        }
	        
	       
	    }
	    return answer;
	    
	}
	
	public boolean isPossble(int[] nums, int maxOperations, int maxAllowed){
	    long requiredOperations=0;
	    
	    for(int i=0;i<nums.length;i++){
	        int operations= (nums[i]-1)/maxAllowed;
	        requiredOperations=requiredOperations+operations;
	    }
	    
	    return requiredOperations<=maxOperations;
	}

}