class Solution {
    public int lengthOfLastWord(String s) {
        // String ss=s.trim();
        // int count=0;
        // for(int i=s.length()-1;i>=0;i--)
        // {
        //    if(s.charAt(i)!=' ')
        //    count++;
        // }
        // return count;
        String [] arr=s.split(" ");
        int len=arr.length-1;
        String temp=arr[len];
        return temp.length();

    }
}