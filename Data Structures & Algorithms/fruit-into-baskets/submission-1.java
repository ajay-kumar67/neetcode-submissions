class Solution {
    public int totalFruit(int[] fruits) {

        Map<Integer,Integer>basket  = new HashMap<>();

        int left = 0;
        int max_fruits = 0; 



        for(int right = 0; right < fruits.length; right++){
            int x = fruits[right];
            basket.put(x, basket.getOrDefault(x,0)+1); 

            while(basket.size() > 2) {
                // update the frequency 
                basket.put(fruits[left], basket.get(fruits[left])-1); // mp[nums[left]]--;

                if(basket.get(fruits[left]) == 0) {
                    basket.remove(fruits[left]);   /// remove the element from the map 
                }
                left++;  // move the left pointer until the mp.size() < 2 it means it has to store only 2 types 
            }
            max_fruits = Math.max(max_fruits, right-left+1);
        }
        return max_fruits;  
    }
}