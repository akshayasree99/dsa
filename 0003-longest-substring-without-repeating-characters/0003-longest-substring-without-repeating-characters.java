class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        int ct=0,i=0,j=0;
        while(j<s.length()){
            if (map.containsKey(s.charAt(j)) && map.get(s.charAt(j)) >= i){
                i=map.get(s.charAt(j))+1;
                map.put(s.charAt(j),j);
            }
            else{
                map.put(s.charAt(j),j);
            }
            ct=Math.max(ct,j-i+1);
            j++;
        }
        return ct;
    }
}