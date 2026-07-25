class Solution {
   public static int maxProduct(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        while(n>0){
            list.add(n%10);
            n/=10;
        }
        Collections.reverse(list);
        Collections.sort(list);
        if(list.size()<2) return 0;
        int product = list.get(list.size()-1) * list.get(list.size()-2);
        return product;
    }   
}