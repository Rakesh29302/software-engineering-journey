
import java.util.*;

public class Main {

    public static void main(String[] args) {
        
     int[] temperatures={73,74,75,71,69,72,76,73};
     
    
    Main res = new Main();
    
    System.out.println(Arrays.toString(res.dailyTemperatures(temperatures)));
    }
    
    
    public int[] dailyTemperatures(int[] temperatures){
        int n = temperatures.length;
     
     int[] result = new int[n];
     
    Deque<Integer> Stack = new ArrayDeque<>();
    Arrays.fill(result, 0);
    for(int i=0;i<n;i++){
        
        while(!Stack.isEmpty() && temperatures[i]>temperatures[Stack.peek()]){
            int index = Stack.pop();
            result[index]= i- index;
        }
        Stack.push(i);
    }
    return result;
    }
}
