// Last updated: 12/1/2026, 7:11:11 PM
1
2class Solution {
3    public List<String> findRepeatedDnaSequences(String s) {
4
5        int k = 10;
6        HashSet<String> seen = new HashSet<>();
7        HashSet<String> repeated = new HashSet<>();
8        List<String> ans = new ArrayList<>();
9
10        int left = 0, right = k;
11
12        while (right <= s.length()) {
13
14            String str = s.substring(left, right);
15
16            if (seen.contains(str)) {
17                if (repeated.add(str)) {
18                    ans.add(str);
19                }
20            } else {
21                seen.add(str);
22            }
23
24            left++;
25            right++;
26        }
27
28        return ans;
29    }
30}
31