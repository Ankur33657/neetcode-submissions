class Solution {
    public int maxArea(int[] heights) {
        int i=0,j=heights.length-1;
        int res=0;
        while(i<j){
            int currLen=j-i;
            int currBrd=Math.min(heights[i],heights[j]);
            int currArea=currLen*currBrd;
            res=Math.max(res,currArea);
            if(heights[i]>heights[j])j--;
            else
            i++;
        }
        return res;
    }
}
