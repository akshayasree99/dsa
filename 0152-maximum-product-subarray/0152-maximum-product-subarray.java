class Solution {
    public int maxProduct(int[] nums) {
        int max=1,prod=1;
        int ans=nums[0];
        for(int i=0;i<nums.length;i++){
            if(prod==0) prod=1;
            prod*=nums[i];
            if(max==0) max=1;
            max*=nums[nums.length-i-1];
            ans=Math.max(ans,Math.max(max,prod));
        }
        return ans;
    }
}