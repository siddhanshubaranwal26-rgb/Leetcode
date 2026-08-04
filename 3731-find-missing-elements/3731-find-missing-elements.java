class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        ArrayList<Integer>arr=new ArrayList<>();
        ArrayList<Integer>ar=new ArrayList<>();
        Arrays.sort(nums);
        int first=nums[0];
        int last=nums[nums.length-1];
        for(int j:nums){
            arr.add(j);
        }
        for(int i=0;i<last-first;i++){
            if(!arr.contains(i+first)) ar.add(i+first);
        }
        return ar;
    }
}