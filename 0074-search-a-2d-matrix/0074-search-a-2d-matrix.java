class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        int n=mat.length;
        int m=mat[0].length;

        int s=0;
        int e=n*m-1;
        while(s<=e){
            int mid=s+(e-s)/2;

            int r=mid/m;
            int c=mid%m;

            if(mat[r][c]==x) return true;
            if(mat[r][c]<x) s=mid+1;
            else e=mid-1;
        }
        return false;
    }
}