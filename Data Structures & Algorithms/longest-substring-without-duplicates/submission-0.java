class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>map = new HashMap<>();
        int max = 0;
        int i=0,j=0;
        while(j<s.length()){
            char ch = s.charAt(j);
           if(map.containsKey(ch)&&i<=map.get(ch))
             i = 1+map.get(ch);
            map.put(ch,j);
            max = Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}
