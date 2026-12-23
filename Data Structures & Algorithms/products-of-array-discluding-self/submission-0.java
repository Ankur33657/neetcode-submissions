class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] lft=new int[n];
        int[] rgt=new int[n];

        for(int i=0;i<n;i++){
            if(i==0)lft[i]=nums[i];
            else
            lft[i]=lft[i-1]*nums[i];
        }
        for(int i=n-1;i>=0;i--){
            if(i==n-1)rgt[i]=nums[i];
            else
            rgt[i]=rgt[i+1]*nums[i];
        }
        int[] res=new int[n];
        res[0]=rgt[1];
        res[n-1]=lft[n-2];
        for(int i=1;i<n-1;i++){
            res[i]=lft[i-1]*rgt[i+1];
        }
        return res;
    }
}  
