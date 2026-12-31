// Last updated: 12/31/2026, 5:15:23 PM
1class Solution {
2    public int candy(int[] ratings) {
3        int total=0;
4        int []candies=new int[ratings.length];
5        Arrays.fill(candies,1);
6        for(int i=1;i<ratings.length;i++){
7            if(ratings[i]>ratings[i-1]){
8                candies[i]=candies[i-1]+1;
9            }
10        }
11        for(int i=ratings.length-2;i>=0;i--){
12            if(ratings[i+1]<ratings[i]){
13                candies[i]=Math.max(candies[i],candies[i+1]+1);
14            }
15        }
16        for(int i:candies){
17            total+=i;
18        }
19        return total;
20    }
21}