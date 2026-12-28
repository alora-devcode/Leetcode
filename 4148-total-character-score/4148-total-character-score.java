class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
      HashMap<Character,Integer>map=new HashMap<>();
      int k=0,sum=0;
      for(char ch:chars.toCharArray())
      map.put(ch,limits[k++]);
      for(int i=0;i<word.length();i++)
      {
        char ch=word.charAt(i);
        if(map.containsKey(ch))
        {
            map.put(ch,map.get(ch)-1);
            sum+=1;
            if(map.get(ch)==0)
            map.remove(ch);
        }
        else
        continue;
      }
      return sum;
    }
}