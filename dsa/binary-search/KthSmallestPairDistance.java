
import java.util.Arrays;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[] nums = {1,6,1};
        int k=3;
		
		Main res = new Main();
		
		int Result = res.search(nums,k);
		System.out.println(Result);
	}
	
	public int search(int[] nums, int k){
	    Arrays.sort(nums);

int low = 0;
int high = nums[nums.length - 1] - nums[0];
int answer = 0;
	    
while (low <= high) {
    int left = 0;
        int count = 0;
    int mid = low + (high - low) / 2;
        for (int right = 0; right < nums.length; right++) {
            while (nums[right] - nums[left] > mid) {
                left++;
            }

            count += right - left;
        }
        if (count >= k) {
          answer = mid;
          high = mid - 1;
        } else {
             low = mid + 1;
        }
	}
	return answer;
}



}