class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        Map<Integer,Integer>map = new TreeMap<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        List<Integer> cnts = new ArrayList<>(map.values());
        Collections.sort(cnts);
        int c = map.size();
        for(int x : cnts){
            if(x<=k){
                k = k - x;
                c--;
            }
            
            if(x>k){
                return c;
            }
        }
        return c;
    }
}




