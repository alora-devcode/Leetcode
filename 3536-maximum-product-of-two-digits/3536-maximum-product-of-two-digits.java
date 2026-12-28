class Solution {
    public int maxProduct(int n) {
        String s=String.valueOf(n);
        int len=s.length();
        char [] arr=new char[len];
        int k=0;
        for(char ch:s.toCharArray())
        {
            arr[k++]=ch;
        }
        Arrays.sort(arr);
        int a=arr[len-1]-'0';
        int b=arr[len-2]-'0';
        return a*b;
    }
}