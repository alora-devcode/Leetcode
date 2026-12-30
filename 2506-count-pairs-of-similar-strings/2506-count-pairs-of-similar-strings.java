class Solution {
    public int similarPairs(String[] words) {
        int n=words.length;
        HashMap<String,Integer>map=new HashMap<>();
        int count=0;
        for(int i=0;i<n;i++)
        {
            HashSet<Character>set=new HashSet<>();
            for(char ch:words[i].toCharArray())
            {
                set.add(ch);
            }
            char [] arr=new char[set.size()];
            int k=0;
            for(char num:set)
            arr[k++]=num;
            Arrays.sort(arr);
            String s=new String(arr);
            count += map.getOrDefault(s, 0);
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        return count;
    }
}