class Solution {
    public int findDuplicate(int[] nums) {
        int n= nums.length;
      HashSet<Integer> set = new HashSet<>();
      for(int i:nums){
        if(set.contains(i)) return i;
        else set.add(i);
        
        
      
      }
      return -1;
    }
}