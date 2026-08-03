class Solution {
    public int missingNumber(int[] nums) {
       int sum=0;
       int arraysum=0;
       int n= nums.length;
       sum= n*(n+1)/2;
       for(int i=0;i<n;i++){
       
        arraysum+=nums[i];
       } 
       int res=sum-arraysum;
       return res;
    }
}