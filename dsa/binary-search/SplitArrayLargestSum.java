
import java.util.Arrays;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[] nums = {7,2,5,10,8};
        int k=2;
		
		Main res = new Main();
		
		int Result = res.splitArray(nums,2);
		System.out.println(Result);
	}
	
	public int splitArray(int[] nums, int k) {
    int low = 0;
    int high = 0;

    // Calculate low and high
    low= Arrays.stream(nums).max().getAsInt();
    high= Arrays.stream(nums).sum();
    int answer = high;

    while (low <= high) {
        int mid = low + (high - low) / 2;
       

        if( canSplit(nums,k,mid)==true){
            answer=mid;
            high=mid-1;
        }
        else{
            low=mid+1;
        }
    }

    return answer;
}
	
private boolean canSplit(int[] nums, int k, int maxSum) {
    int subarrays = 1;
    int currentSum = 0;

    for (int num : nums) {
        if (currentSum + num <= maxSum) {
            currentSum += num;
        } else {
            subarrays++;
            currentSum = num;
        }
    }

    return subarrays <= k;
}
	
}