class Solution {
    public class Pair{
        private int first;
        private int second;
        Pair(int first,int second){
            this.first=first;
            this.second=second;
        }

    }
    public int[] twoSum(int[] nums, int target) {
      List<Pair> li=new ArrayList<>();
      for(int i=0;i<nums.length;i++){
        li.add(new Pair(nums[i],i));
      }
      li.sort((a,b)->Integer.compare(a.first,b.first));
      int i=0,j=nums.length-1;
      while(i<j){
        int sm=li.get(i).first + li.get(j).first;
        if(sm==target){
           int[] res={li.get(i).second,li.get(j).second};
            Arrays.sort(res);
            return res;
        }
        else if(sm>target){
            j--;
        }
        else
        i++;
      }
      return new int[]{};
    }
}
