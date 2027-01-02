class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int[] left=new int[n];
        int[] right=new int[n];
       
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[i]<=heights[st.peek()])st.pop();
            if(st.isEmpty())left[i]=0;
            else
            left[i]=st.peek()+1;
            st.push(i);
        }
        while(!st.isEmpty())st.pop();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && heights[i]<=heights[st.peek()])st.pop();
            if(st.isEmpty())right[i]=n-1;
            else
            right[i]=st.peek()-1;
            st.push(i);
        }
        int res=0;
        // for(int i=0;i<n;i++){
        //    System.out.println(left[i] + " " + right[i] + " " + (right[i] - left[i]));
        // }
        for(int i=0;i<n;i++){
            int len=right[i]-left[i]+1;
            int currArea=len*heights[i];
            res=Math.max(res,currArea);
        }
        return res;
    }
}
