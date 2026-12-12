class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int ct=1,max=1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]) continue;
            else if(nums[i]+1==nums[i+1]) ct++;
            else ct=1;
            max=Math.max(max,ct);
        }
        return max;
    }
}