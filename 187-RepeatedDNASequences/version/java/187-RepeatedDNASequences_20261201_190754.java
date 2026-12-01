// Last updated: 12/1/2026, 7:07:54 PM
1class Solution {
2    public List<String> findRepeatedDnaSequences(String s) {
3        int k=10;
4        HashMap <String,Integer> map=new HashMap<>();
5        List <String> ans=new ArrayList<>();
6        int left=0,right=k;
7        while(right<=s.length()){
8            String str=s.substring(left,right);
9            map.put(str,map.getOrDefault(str,0)+1);
10            if(map.get(str)>1&&!ans.contains(str)){
11                ans.add(str);
12            }
13            left++;
14            right++;
15        }
16        return ans;
17    }
18}