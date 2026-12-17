// Last updated: 12/18/2026, 3:12:33 AM
1class Solution {
2    public int[] asteroidCollision(int[] asteroids) {
3        int n=asteroids.length;
4        Stack <Integer> stk=new Stack<Integer> ();
5       
6        for(int i=0;i<n;i++){
7            int num=asteroids[i];
8            if(num>0){
9                stk.push(num);
10            }
11            else{
12                while(!stk.isEmpty()&&stk.peek()>0&&stk.peek()<Math.abs(num)){
13                    stk.pop();
14                }
15                if(!stk.isEmpty()&&stk.peek()==Math.abs(num)){
16                stk.pop();
17            }
18            else if(stk.isEmpty()||stk.peek()<0){
19                stk.push(num);
20            }
21            }
22            
23        }
24        return stk.stream().mapToInt(Integer::intValue).toArray();
25    }
26}