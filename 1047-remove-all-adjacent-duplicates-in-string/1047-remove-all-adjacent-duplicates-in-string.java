class Solution {
    public String removeDuplicates(String s) {
        Stack<Character>stk=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            if(!stk.isEmpty()&&stk.peek()==ch)
            {
               stk.pop();
            }
            else
            stk.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        while(!stk.isEmpty())
        {
            sb.insert(0,stk.pop());
        }
        String ss=String.valueOf(sb);
        return ss;
    }
}