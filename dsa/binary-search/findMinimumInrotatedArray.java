
import java.util.Arrays;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[] nums = {3,4,5,1,2};

		
		Main res = new Main();
		
		int Result = res.findMin(nums);
		System.out.println(Result);
	}
	
    public int findMin(int[] nums) {
    // Your implementation
    int low=0;
    int high=nums.length-1;
    
    while(low<high){
        
        int mid=low+(high-low)/2;
        
        if(nums[mid]>nums[high]){
            low=mid+1;
        }
        else{
            high=mid;
        }
        
    }
    return nums[low];
    
    }
	
}