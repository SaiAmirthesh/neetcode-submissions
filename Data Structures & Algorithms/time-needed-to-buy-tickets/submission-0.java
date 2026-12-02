class Solution {

    class Pair{
        int ticket;
        int ind;

        Pair(int ticket,int ind){
            this.ticket = ticket;
            this.ind = ind;
        }
    }


    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Pair>q = new ArrayDeque<>();
        int n = tickets.length;
        for(int i=0;i<n;i++){
            q.offer(new Pair(tickets[i],i));
        }
        int t = 0;
        while(!q.isEmpty()){
            Pair a = q.poll();
            t++;
            a.ticket--;
            if(a.ticket==0){
                if(a.ind==k){
                    return t;
                }
            }else{
                q.offer(a);
            }
        }
        return t;
    }
}