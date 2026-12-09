class Solution {
    
    int[] dr = {1,0,-1,0};
    int[] dc = {0,1,0,-1};

    public int minimumEffortPath(int[][] heights) {
        int n = heights.length; 
        int m = heights[0].length;
        int[][] dist = new int[n][m];

        for(int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->Integer.compare(a[0],b[0])
        );

        dist[0][0] = 0;

        pq.offer(new int[]{0,0,0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();

            int eff = curr[0];
            int r = curr[1];
            int c = curr[2];
            
            if(eff>dist[r][c]){
                continue;
            }

            if(r==n-1 && c==m-1){
                return eff;
            }

            for(int i=0;i<4;i++){
                int nr = r+dr[i];
                int nc = c+dc[i];

                if(nr>=0 && nc>=0 && nr<n && nc<m){
                    int diff = Math.abs(heights[r][c] - heights[nr][nc]);
                    int newEff = Math.max(diff,eff);

                    if(newEff<dist[nr][nc]){
                        dist[nr][nc] = newEff;
                        pq.offer(new int[]{newEff,nr,nc});
                    }
                }
            }
        }
        return -1;
    }
}