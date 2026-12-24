class Solution {
    public int findKthPositive(int[] arr, int k) {
        boolean flag=false;
        int n=arr.length;
        int temp=k;
        int max=0,count=0;
        Set<Integer>set=new HashSet<>();
        for(int num:arr)
        set.add(num);
        for(int i=0;i<n;i++)
        max=Math.max(max,arr[i]);
        for(int i=1;i<=max;i++)
        {
            if(!set.contains(i))
            {
                count++;
                if(count==temp)
                {
                    flag=true;
                    return i;
                }
                k--;
            }
        }
        if(!flag)
        {
            while(k>0)
            {
                max++;
                k--;
            }
        }
        return max;
    }
}