class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n=nums.length;
        int [] ans=new int[n+n];
        int k=0;
        for(int i=0;i<nums.length;i++)
        ans[k++]=nums[i];
        for(int i=nums.length-1;i>=0;i--)
        ans[k++]=nums[i];
        return ans;
    }
}