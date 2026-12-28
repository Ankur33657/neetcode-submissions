class Solution {

    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        int i=0;
        int res=0;
        while(i<tokens.length){
          String str=tokens[i];
          i++;
          if(str.equals("+")){
            int first=st.pop();
            int second=st.pop();
            res=first+second;
            st.push(res);
          }else if(str.equals("-")){
            int first=st.pop();
            int second=st.pop();
            res=second-first;
            st.push(res);

          }else if(str.equals("*")){
            int first=st.pop();
            int second=st.pop();
            res=first*second;
            st.push(res);

          }else if(str.equals("/")){
            int first=st.pop();
            int second=st.pop();
            res=second/first;
            st.push(res);

          }else{
            st.push(Integer.parseInt(str));
          }
        }
        return st.peek();
    }
}
