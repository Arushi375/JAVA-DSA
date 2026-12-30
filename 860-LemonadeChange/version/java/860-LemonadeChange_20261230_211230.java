// Last updated: 12/30/2026, 9:12:30 PM
1class Solution {
2    public boolean lemonadeChange(int[] bills) {
3        int n5=0;
4        int n10=0;
5        int i=0;
6        while(i<bills.length){
7            if(bills[i]==5){
8                n5+=1;
9            }
10            else if(bills[i]==10){
11                if(n5>0){
12                    n5-=1;
13                    n10+=1;
14                }
15                else{
16                    return false;
17                }
18            }
19            else {
20                if(n5>0&&n10>0)
21                    {
22                        n5-=1;
23                        n10-=1;
24                    }
25                else if(n5>2){
26                        n5-=3;
27                    }
28                
29                else{
30                    return false;
31                }
32            }
33            i++;
34        }
35        return true;
36    }
37}