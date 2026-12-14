// Last updated: 12/14/2026, 11:14:26 AM
class Solution {
    public int twoEggDrop(int n) 
    {
        int iSum = 1;
        int iCount = 1;

        while(iSum < n)
        {
            iCount++;
            iSum = iCount*(iCount + 1)/2;
        } 

        return iCount;    
    }
}