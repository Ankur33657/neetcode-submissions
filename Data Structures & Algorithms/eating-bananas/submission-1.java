class Solution {

    public static long getTime(int []piles,int mid){
        long timetaken=0;
        for(int i=0;i<piles.length;i++){
            timetaken+=((piles[i]/mid) + (piles[i] % mid == 0 ? 0 : 1));
        }
        return timetaken;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int i=1,j=0;
        for(int k=0;k<n;k++){
            j=Math.max(j,piles[k]);
        }

        while(i<=j){
            int mid=i+((j-i)/2);
            long timeTaken=getTime(piles,mid);
            if(timeTaken<=h){
                j=mid-1;
            }else{
                i=mid+1;
            }
        }
        return i;
    }
}
