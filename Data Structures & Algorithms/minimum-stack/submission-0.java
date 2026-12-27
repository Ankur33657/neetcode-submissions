class MinStack {

    Stack<Integer> st=new Stack<>();
    public MinStack() {
    }
    
    public void push(int val) {
        st.push(val);
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        int mn=Integer.MAX_VALUE;
        Stack<Integer> st1=new Stack<>();
        while(!st.isEmpty()){
            int v=st.pop();
            mn=Math.min(mn,v);
            st1.push(v);
        }
        while(!st1.isEmpty()){
            st.push(st1.pop());
        }
        return mn;
    }
}
