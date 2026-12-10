class Solution {
    public int lengthOfLongestSubstring(String s) {


        Set<Character>charSet = new HashSet<>();
        int l= 0;
        int maxi = 0;

        for(int r = 0; r < s.length(); r++) {

            while(charSet.contains(s.charAt(r))){ // loop until get the valid window 
               charSet.remove(s.charAt(l));
               l++;

            }
            charSet.add(s.charAt(r)); // add the ch if its not found 
            maxi = Math.max(maxi, r-l+1);
        }
        return maxi;



        
    }
}
