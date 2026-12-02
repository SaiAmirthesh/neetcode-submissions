class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;

        int l = 0;
        int r = n-1;
        int max = 0;
        while(l<r){
            if(heights[l]>=heights[r]){
                int maxl = (r-l)*heights[r];
                max = Math.max(max,maxl);
                r--;
            }else{
                int maxr = (r-l)*heights[l];
                max = Math.max(max,maxr);
                l++;
            }
        }
        return max;
    }
}
