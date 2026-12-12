class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Map<String,List<Integer>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
            String s=strs[i];
            char a[]=s.toCharArray();
            Arrays.sort(a);
            String t=new String(a);
            if(!map.containsKey(t)){
                List<Integer>l=new ArrayList<>();
                l.add(i);
                map.put(t,l);
            }
            else{
                 map.get(t).add(i);
            }
        }
        for(List<Integer> l : map.values()){
            List<String> list= new ArrayList<>();
            for(int i=0;i<l.size();i++){
                list.add(strs[l.get(i)]);
            }
            ans.add(list);
        }
        return ans;
    }
}