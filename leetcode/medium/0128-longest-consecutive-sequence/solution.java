class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0 ;i<nums.length;i++){
            set.add(nums[i]);
        }
        int ans = 0;
        for(int m : set){
            int t = m;
            if(!set.contains(t-1)){
            int s = 1;
            while(set.contains(t + 1)){
                s++;
                t++;
            }
            ans = Math.max(ans,s);
            }
        }
        return ans;
    }
}