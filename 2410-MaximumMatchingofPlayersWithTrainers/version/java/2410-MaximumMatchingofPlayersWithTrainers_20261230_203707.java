// Last updated: 12/30/2026, 8:37:07 PM
1class Solution {
2    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
3        Arrays.sort(players);
4        Arrays.sort(trainers);
5        int ability=0;
6        int capacity=0;
7        while(ability<players.length&&capacity<trainers.length){
8            if(trainers[capacity]>=players[ability]){
9                ability++;
10            }
11            capacity++;
12        }
13        return ability;
14    }
15}