class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        int i=0,j=m-1;
        while(i<=j){
            int mid=i+((j-i)/2);
            if(matrix[mid][0]==target)return true;
            else if(matrix[mid][0]>target){
                j=mid-1;
            }else{
                i=mid+1;
            }
        }
        int l=0,k=n-1;
      
      
        while(l<=k){
            int mid=l+((k-l)/2);
            if(matrix[i-1][mid]==target)return true;
            else if(matrix[i-1][mid]>target)k=mid-1;
            else
            l=mid+1;
        }
        return false;
    }
}
