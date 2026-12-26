class Solution {
public:
    int totalFruit(vector<int>& fruits) {

        unordered_map<int,int>mp;
        int maxL = 0;
        int i = 0; // left pointer 


        // for(int num : fruits) {
        //    mp[num]++;
        // }

       for(int j=0; j < fruits.size(); j++) {
           mp[fruits[j]]++;
        // for In-valid condition 
        while(mp.size() > 2) {
            // if there are > 2 types then remove 1 from the map 
            mp[fruits[i]]--;
            if(mp[fruits[i]] == 0) {
                mp.erase(fruits[i]);
            }
            i++;
        }
        // for valid condition 
        maxL = max(maxL, j-i+1);
       }
       return maxL;  
    }
};