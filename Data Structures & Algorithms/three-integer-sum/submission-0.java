class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>>li=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            int tar=0-nums[i];
            int j=i+1,k=nums.length-1;
            if(i>0 && nums[i]==nums[i-1])continue;
            while(j<k){
              int sm=nums[j]+nums[k];
              if(sm==tar){
                li.add(Arrays.asList(nums[i],nums[j],nums[k]));
                j++;
                k--;
              }else if(sm>tar)k--;
              else 
              j++;
            }
        }
        return li;
    }
}
