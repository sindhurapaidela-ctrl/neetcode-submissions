class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int num:nums)
          map.put(num,Boolean.FALSE);
        int max_length = 0;
        for(int num:nums){
            int current_length = 1;
            //true elements ni skip cheyyadaniki
            if(map.get(num)==true)
              continue;
              //Make the first or current num as true
            map.put(num,Boolean.TRUE);
            int nextnum = num+1;
            while(map.containsKey(nextnum) && map.get(nextnum)==false){
                  current_length++;
                  map.put(nextnum,Boolean.TRUE);
                  nextnum++;
            }
            int prev = num-1;
            while(map.containsKey(prev)&&map.get(prev)==false){
                current_length++;
                map.put(prev,Boolean.TRUE);
                prev--;
            }
            max_length = Math.max(current_length,max_length);
        }
        return max_length;
    }
}
