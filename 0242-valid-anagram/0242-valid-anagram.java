class Solution {
    public boolean isAnagram(String s, String t) {
        int n1=s.length();
        int n2=t.length();
        if(n1!=n2)
        return false;
        char [] ch=new char[n1];
        char [] ch2=new char[n2];
        for(int i=0;i<n1;i++)
        {
            ch[i]=s.charAt(i);
        }
        for(int i=0;i<n2;i++)
        {
            ch2[i]=t.charAt(i);
        }
        Arrays.sort(ch);
        Arrays.sort(ch2);
        for(int i=0;i<n1;i++)
        {
            if(ch[i]!=ch2[i])
            return false;
        }
        return true;
    }
}