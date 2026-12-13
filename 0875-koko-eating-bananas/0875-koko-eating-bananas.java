class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int s=1;
        int e=0;
        for(int num:piles) e=Math.max(e,num);
        while(s<e){
            int m=s+(e-s)/2;
            int sum=0;
            for(int num:piles){
                sum+=num/m;
                if(num%m != 0) sum++;
            }
            if(sum<=h){
                e=m;
            }
            else{
                s=m+1;
            }
        }
        return e;
    }
}