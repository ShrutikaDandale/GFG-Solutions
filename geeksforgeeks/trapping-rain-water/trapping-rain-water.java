class Solution {
    public int maxWater(int arr[]) {
        // code here
        int i=0;
        
        // left subarray
        
            int leftsub[] = new int[arr.length];
            leftsub[0] = arr[0];
            
            for(i=1; i<arr.length; i++){
            leftsub[i] = Math.max(arr[i], leftsub[i-1]);
        }
        
        // right subarray
       int rightsub[] = new int[arr.length];
       rightsub[arr.length-1] = arr[arr.length-1];
       
       for(i=arr.length-2; i>=0; i--){
           rightsub[i] = Math.max(arr[i], rightsub[i+1]);
       }
       
       int trappedwater = 0;
       for(i=0; i<arr.length; i++){
       int waterlevel = Math.min(rightsub[i], leftsub[i]);
       trappedwater = trappedwater + (waterlevel - arr[i]);
       }
       
       return trappedwater;
    }
    
}
