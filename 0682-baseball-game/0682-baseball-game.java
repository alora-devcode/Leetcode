class Solution {
    public int calPoints(String[] operations) {
       Stack<Integer>stk=new Stack<>();
       int n=operations.length;
       int a=0;
       int b=0;
       int p=0;
       for(int i=0;i<n;i++)
       {
        String str=operations[i];
        //int ch=Integer.parseInt(str);
        if(str.equals("+"))
        {
            if(!stk.isEmpty())
            {
                a=stk.pop();
                if(!stk.isEmpty())
                b=stk.peek();
                stk.push(a);
                stk.push(a+b);
            }
            
        }
        else if(str.equals("D"))
        {
            if(!stk.isEmpty())
            {
                p=stk.peek();
                stk.push(p*2);
            }
            
        }
        else if(str.equals("C"))
        {
            if(!stk.isEmpty())
            stk.pop();
        }
        else
        stk.push(Integer.parseInt(str));
       }
       
       int sum=0;
       while(!stk.isEmpty())
       {
        int o=stk.pop();
        sum=sum+o;
       }
       return sum;
    }
}