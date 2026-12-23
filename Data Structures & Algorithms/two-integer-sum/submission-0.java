class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i=0,j=nums.length-1;
        while(i<j){
            int sm=nums[i] + nums[j];
            if(sm==target)
            return new int[]{i,j};
            else if(sm>target)j--;
            else
            i++;
        }
        return new int[]{-1};
    }
}
