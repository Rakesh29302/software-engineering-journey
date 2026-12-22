
import java.util.*;

public class Main {

    public static void main(String[] args) {
        
     int[] nums={4,5,2,10,8};
     int n = nums.length;
     
     int[] result = new int[n];
     
    Deque<Integer> Stack = new ArrayDeque<>();
    Arrays.fill(result, -1);
    
    for(int i=0;i<n;i++){
        
        while(!Stack.isEmpty() && nums[i]>nums[Stack.peek()] ){
            int index = Stack.pop();
            result[index]=nums[i];
        }
        Stack.push(i);
    }
   System.out.println(Arrays.toString(result));
    }
    
}
