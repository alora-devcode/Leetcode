class Solution {
    public void sortColors(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums)
        map.put(num,map.getOrDefault(num,0)+1);
        int zero=0,one=0,two=0;
        if(map.containsKey(0))
        zero=map.get(0);
        if(map.containsKey(1))
        one=map.get(1);
        if(map.containsKey(2))
        two=map.get(2);
        int k=0;
        while(zero>0)
        {
            nums[k++]=0;
            zero--;
        }
        while(one>0)
        {
            nums[k++]=1;
            one--;
        }
        while(two>0)
        {
            nums[k++]=2;
            two--;
        }
    }
}