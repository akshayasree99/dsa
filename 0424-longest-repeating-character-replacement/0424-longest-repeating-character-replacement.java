class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer>map=new HashMap<>();
        int i=0,j=0,maxF=0,ans=0,n=s.length();
        int feq[]=new int[26];
        while(j<n){
            feq[s.charAt(j)-'A']++;
            maxF=Math.max(maxF,feq[s.charAt(j) - 'A']);
            int l=j-i+1;
            while(((j-i+1)-maxF)>k){
                feq[s.charAt(i)-'A']--;
                i++;
            }
            ans=Math.max(ans,j-i+1);
            j++;
        }
        return ans;
    }
}