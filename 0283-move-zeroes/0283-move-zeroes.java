class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int left=0,right=1;
        int k=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]!=0)
            {
              nums[k++]=nums[i];
            }
        }
        for(int i=k;i<n;i++)
        nums[i]=0;

    }
}