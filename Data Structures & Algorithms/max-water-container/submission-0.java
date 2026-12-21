class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int left = 0;
        int right = heights.length-1;
        while(left<right){
             int length = Math.min(heights[left],heights[right]);
             int breadth = right-left;
             int area = length*breadth;
             max = Math.max(area,max);
             if(heights[left]>heights[right])
               right--;
            else
             left++;
        }
        return max;
    }
}
