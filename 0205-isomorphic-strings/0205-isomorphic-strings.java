class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Character> smap = new HashMap<>();
        HashMap<Character,Character> tmap = new HashMap<>();  
        int i=0;
        while(i<s.length()){
            if (smap.containsKey(s.charAt(i))&& smap.get(s.charAt(i)) != t.charAt(i)){
                return false;
            }
            else {
               smap.put(s.charAt(i),t.charAt(i));    
            }
             if (tmap.containsKey(t.charAt(i))&& tmap.get(t.charAt(i)) != s.charAt(i)){
                return false;
            }
            else {
               tmap.put(t.charAt(i),s.charAt(i));    
            }
            i++;    
        }
        return true;
    }
}