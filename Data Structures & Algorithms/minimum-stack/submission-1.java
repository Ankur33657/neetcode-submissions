class MinStack {

    Stack<Integer> st=new Stack<>();
    Map<Integer,Integer> mp=new TreeMap<>();
    public MinStack() {
    }
    
    public void push(int val) {
        st.push(val);
        mp.put(val,mp.getOrDefault(val,0)+1);
    }
    
    public void pop() {
        int val=st.pop();
        int getCount=mp.getOrDefault(val,0);
        if(getCount==1)mp.remove(val);
        else
        mp.put(val,getCount-1);
        
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
       for(Integer key:mp.keySet()){
        return key;
       }
       return -1;
    }
}
