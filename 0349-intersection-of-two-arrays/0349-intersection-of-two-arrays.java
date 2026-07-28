class Solution {
     public static int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();

         for (int i : nums1) {
             list1.add(i);
         }
        int k=0;
        
       
            for(int j=0;j<nums2.length;j++){
                if(list1.contains(nums2[j]) && !list.contains(nums2[j])){
                    list.add(nums2[j]);
                }
                
            }
        
        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }
        return res;
    }
}