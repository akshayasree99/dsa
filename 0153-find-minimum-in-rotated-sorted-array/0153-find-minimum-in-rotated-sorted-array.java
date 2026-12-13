class Solution {
    public int findMin(int[] nums) {
        int s=0;
        int e=nums.length-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if(m<nums.length-1 && nums[m]>nums[m+1]) return nums[m+1];
            if(m>0 && nums[m]<nums[m-1]) return nums[m];
            if(nums[m]<nums[e]) e=m-1;
            else s=m+1;
        }
        return nums[0];
    }
}

/*

1. check neighbours of middle , if immediate right is small , then that is ans
2. if left of middle is big then middle is ans 
3. if middle is small then end , ans is somewhere right side
4. else if middle is greater than end , ans is at left side
5. if everything is sorted already , return nums[0] 

*/