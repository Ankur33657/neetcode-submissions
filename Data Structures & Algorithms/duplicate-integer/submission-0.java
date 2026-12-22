class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int val=mp.getOrDefault(nums[i],0);
            if(val!=0)return true;
            mp.put(nums[i],1);
        }
        return false;

    }
}