class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {

       if(k <= 1) {return 0;}

        int left = 0;
        int cnt = 0;
        int product = 1; 


        for(int right = 0; right < nums.length; right++){

            product *= nums[right];
      
            while(product >= k){

                product = product / nums[left++]; // eliminate value at nums[left] 

               // left++; // move the left pointer until the window becomes valid (prod < k)
            }
      

            // if window is valid (subarray product < k) 
            cnt += (right-left+1);
        }
        return cnt;
        
    }
}