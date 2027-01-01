class Solution {
    public class Pair{
        private int pos;
        private int speed;
        Pair(int pos,int speed){
            this.pos=pos;
            this.speed=speed;
        }
    }
    public int carFleet(int target, int[] position, int[] speed) {
        int res=0;
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Integer.compare(b.pos,a.pos));
        for(int i=0;i<speed.length;i++){
            pq.offer(new Pair(position[i],speed[i]));
        }
        while(!pq.isEmpty()){
            Pair first=pq.poll();
            double time=(target-first.pos)/(first.speed*1.0);
            while(!pq.isEmpty() && time>=(target-pq.peek().pos)/(pq.peek().speed*1.0)){
                pq.poll();
            }
            res++;
        }
        return res;
    }
}
