class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxi = 0;

         for(int i=0; i < n; i++) {
            Set<Character>charSet = new HashSet<>();
            for(int j=i; j < n; j++) {
                char c = s.charAt(j); // s[j]
                if(charSet.contains(c)) {
                    break;
                }
                charSet.add(c);
                maxi = Math.max(maxi, charSet.size());
            }
         }
         return maxi;



    }
}
