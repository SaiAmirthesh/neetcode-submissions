class Solution {
    public int minimumIndex(List<Integer> nums) {
        int n = nums.size();
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(nums.get(i),map.getOrDefault(nums.get(i),0)+1);
        }

        int val = -1;
        int rep = Integer.MIN_VALUE;
        for(int key : map.keySet()){
            if(map.get(key)>rep){
                val = key;
                rep = map.get(key);
            }
        }

        if(rep==Integer.MIN_VALUE) return -1;

        int dominant = -1;
        int check = rep*2;
        if(check>=n){
            dominant = val;
        }else{
            return -1;
        }

        int lc=0;
        for(int i=0;i<n-1;i++){
            if(nums.get(i)==dominant){
                lc++;
            }
            int rc = rep-lc;
            if(lc*2>(i+1) && rc*2>(n-i-1)){
                return i;
            }
        }

        return -1;
    }
}