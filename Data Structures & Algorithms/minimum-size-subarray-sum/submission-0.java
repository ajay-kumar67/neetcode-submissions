class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int currSum = 0;
        int mini = Integer.MAX_VALUE; // 1e9 

        for(int right = 0; right < nums.length; right++){
             currSum += nums[right];
              
               // try to minimize the length for valid condition (currSum >= target)
                while(currSum >= target) {
                    mini = Math.min(mini, right-left+1); 
                    currSum -= nums[left];
                    left++;
                }
              
               
        }
           return mini == Integer.MAX_VALUE ? 0 : mini;
        
    }
}