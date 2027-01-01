class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> Integer.compare(b,a));
        for(int stone:stones){
            pq.offer(stone);
        }
        while(pq.size()>1){
            int el1=pq.poll();
            int el2=pq.poll();
            if(el1>el2){
              el1=el1-el2;
              pq.offer(el1);
            }else if(el1<el2){
                el2=el2-el1;
                pq.offer(el2);
            }
        }
        if(pq.isEmpty())return 0;
        return pq.poll();
    }
}
