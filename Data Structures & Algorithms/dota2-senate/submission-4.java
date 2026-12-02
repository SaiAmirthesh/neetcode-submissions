class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> rad = new ArrayDeque<>();
        Queue<Integer> dire = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(senate.charAt(i)=='D'){
                dire.offer(i);
            }else{
                rad.offer(i);
            }
        }

        while(!rad.isEmpty() && !dire.isEmpty()){
            int r = rad.poll();
            int d = dire.poll();

            if(r<d){
                rad.offer(r+n);
            }else{
                dire.offer(d+n);
            }
        }

        return (rad.isEmpty() ? "Dire" : "Radiant"); 
    }
}