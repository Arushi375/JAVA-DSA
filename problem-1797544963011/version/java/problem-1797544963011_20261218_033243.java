// Last updated: 12/18/2026, 3:32:43 AM
1class Solution {
2    public int[] asteroidCollision(int[] asteroids) {
3        int n=asteroids.length;
4        int []stk=new int[n];
5        int top=0;
6        for(int i=0;i<n;i++){
7            int num=asteroids[i];
8            boolean alive=true;
9            while(alive&&num<0&&top>0&&stk[top-1]>0){
10                if(stk[top-1]<-num){top--;}
11                else if (stk[top - 1] == -num) { top--; alive = false; }
12                else alive = false;
13            }
14            if(alive){
15                stk[top++]=num;
16            }
17        }
18        return Arrays.copyOf(stk, top);
19    }
20}