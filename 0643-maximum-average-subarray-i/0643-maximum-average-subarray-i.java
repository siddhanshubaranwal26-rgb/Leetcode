class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max= Integer.MIN_VALUE;
        double avg=0;
        double sum=0;
        int j=0;
        int i=0;
        while(j<nums.length){
            if(i==0 &&j<k){
                sum+=nums[j];
            }
            if(j>=k){
                sum+=nums[j];
                sum-=nums[i];
                i++;
                
            }  
             j++;
                avg=sum/k;
            if(avg>max && j>=k)max=avg;
        }
        return max;
    }
}