class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer>map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(char c : t.toCharArray()){
            map.put(c,map.getOrDefault(c,0)-1);

            if(map.get(c)==0){
                map.remove(c);
            }

        }

        for(char key : map.keySet()){
            if(map.get(key)!=0){
                return false;
            }
        }
        return true;
    }
}
