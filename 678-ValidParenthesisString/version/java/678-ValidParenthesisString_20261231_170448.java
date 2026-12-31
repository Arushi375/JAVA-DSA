// Last updated: 12/31/2026, 5:04:48 PM
1class Solution {
2    public boolean checkValidString(String s) {
3        int max=0;
4        int min=0;
5        for(int i=0;i<s.length();i++){
6            char ch=s.charAt(i);
7            if(ch=='('){
8                max+=1;
9                min+=1;
10            }
11            else if(ch==')'){
12                max=max-1;
13                min=min-1;
14            }
15            else{
16                min--;
17                max++;
18            }
19            if(max<0){
20                return false;
21            }
22            min=Math.max(min,0);
23        }
24        return min==0;
25    }
26}