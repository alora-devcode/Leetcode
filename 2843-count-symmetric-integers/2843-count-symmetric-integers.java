class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int c=0;
        for(int i=low;i<=high;i++)
        {
            int temp=i;
            int len=0;
            while(temp>0)
            {
                len++;
                temp/=10;
            }
            temp=i;
            int temp1=i;
            if(len==1||len==3)continue;
            else if(len==2)
            {
                int a=temp%10;
                int b=temp1/10;
                if(a==b)c++;
            }
            else if(len==4)
            {
                int a=temp%100;
                int b=temp1/100;
                int s=0,s1=0;
                while(a>0)
                {
                    s=s+a%10;
                    a/=10;
                }
                while(b>0)
                {
                    s1=s1+b%10;
                    b/=10;
                }
                if(s==s1)c++;
            }
        }
        return c;
    }
}