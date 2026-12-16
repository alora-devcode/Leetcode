class Solution {
    public boolean isValid(String s) {
        Stack<Character>stk=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            if(ch==')')
            {
               if(!stk.isEmpty())
               {
                char temp=stk.pop();
                if(temp!='(')
                return false;
               }
               else if(stk.isEmpty())
               return false;
            }
            else if(ch==']')
            {
               if(!stk.isEmpty())
               {
                char temp=stk.pop();
                if(temp!='[')
                return false;
               }
               else if(stk.isEmpty())
               return false;
            }
            else if(ch=='}')
            {
               if(!stk.isEmpty())
               {
                char temp=stk.pop();
                if(temp!='{')
                return false;
               }
               else if(stk.isEmpty())
               return false;
            }
            else
            stk.push(ch);
        }
        return stk.isEmpty()?true:false;
    }
}