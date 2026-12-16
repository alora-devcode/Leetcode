class Solution {
    public boolean isPalindrome(String s) {
       StringBuilder sb=new StringBuilder();
       for(int i=0;i<s.length();i++)
       {
        if(Character.isLetterOrDigit(s.charAt(i)))
        sb.append(Character.toLowerCase(s.charAt(i)));
       } 
       StringBuilder sb1=new StringBuilder();
       for(int i=s.length()-1;i>=0;i--)
       {
        if(Character.isLetterOrDigit(s.charAt(i)))
        sb1.append(Character.toLowerCase(s.charAt(i)));
       }
       String s1=sb.toString();
       String s2=sb1.toString();
       return s1.equals(s2);
    }
}