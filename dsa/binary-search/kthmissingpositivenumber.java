

public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[] arr = {2,3,4,7,11};
		int k=2;
		
		Main res = new Main();
		
		int Result = res.kthmissingnumber(arr,k);
		System.out.println(Result);
	}
	
	
	public int kthmissingnumber(int [] arr, int k){
	    int answer=-1;
	    int low=0;
	    int high= arr.length-1;
	    
	    
	    while(low<=high){
	        int mid= low+(high-low)/2;
	        
	        boolean found = foundPlace(arr,k,mid);
	        
	        if(found){
	            high=mid-1;
	        }
	        else{
	            low=mid+1;
	        }
	        
	        
	    }
	    if (low == 0) {
          answer = k;
        } else {
          int missing = arr[low - 1] - low;
          answer = arr[low - 1] + (k - missing);
        }
	    
	    
	    return answer;
	}
	
	public boolean foundPlace(int[] arr, int k, int mid){
	    int missing = arr[mid] - (mid + 1);
	    
	    return missing>=k;
	}
	
}