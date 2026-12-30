// Last updated: 12/30/2026, 10:02:54 PM
1class Solution {
2    public boolean canPlaceFlowers(int[] flowerbed, int n) {
3        if(n==0){
4            return true;
5        }
6        for(int i=0;i<flowerbed.length;i++){
7            if(flowerbed[i]==0&&(i==0||flowerbed[i-1]==0)&&(i==flowerbed.length-1||flowerbed[i+1]==0)){
8                flowerbed[i]=1;
9                n--;
10                if(n==0){
11                    return true;
12                }
13            }
14        }
15        return false;
16    }
17}