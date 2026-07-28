class Solution {
     public static int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> list = new HashSet<>();
        HashSet<Integer> list1 = new HashSet<>();

         for (int i : nums1) {
             list1.add(i);
         }
            for(int i:nums2){
                if(list1.contains(i)){
                    list.add(i);
                }
                
            }
        
        int[] res = new int[list.size()];
        int i = 0;
        for (int val: list) {
            res[i++] = val;
        }
        return res;
    }
}