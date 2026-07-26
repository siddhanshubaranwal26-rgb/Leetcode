class Solution {
    public static int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int i=nums.length-1;
        int product1=nums[i]*nums[i-1]*nums[i-2];
        int product2=nums[0]*nums[1]*nums[i];
        if(product1>product2) return product1;
        else{
        return product2;}
    }
}