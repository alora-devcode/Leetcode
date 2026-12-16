class Solution {
    public int largestAltitude(int[] gain) {
        int max=Integer.MIN_VALUE;
        int temp=0;
        for(int i=0;i<gain.length;i++)
        {
            temp=temp+gain[i];
            max=Math.max(max,temp);
        }
        return max<0?0:max;
    }
}