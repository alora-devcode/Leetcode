class Solution {
    public int minDeletion(String s, int k) {
        int [] freq=new int[26];
        for(int i=0;i<s.length();i++)
        freq[s.charAt(i)-'a']++;
        Arrays.sort(freq);
        int dis=0;
        for(int i=0;i<freq.length;i++)
        {
            if(freq[i]>0)
            {
                dis++;
            }
        }
        int remove=dis-k;
        int del=0;
        for(int i=0;i<26&&remove>0;i++)
        {
            if(freq[i]>0)
            {
                del+=freq[i];
                remove--;
            }
        }
        return del;
    }
}