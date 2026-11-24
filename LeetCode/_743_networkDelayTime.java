import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class _743_networkDelayTime {
    public static class Pair implements Comparable<Pair>{
        int node;
        int time;
        Pair(int node, int time){
            this.node = node;
            this.time = time;
        }

        public int compareTo(Pair p){
            if(this.time==p.time) return this.node - p.node;
            return this.time - p.time;
        }
    }
    public static int networkDelayTime(int[][] times, int n, int k) {
        List<List<Pair>> adj = new ArrayList<>();
        int[] time = new int[n+1];
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
            time[i] = Integer.MAX_VALUE;
        }
        time[k] = 0;
        for(int[] edge : times){
            adj.get(edge[0]).add(new Pair(edge[1],edge[2]));
        }

        PriorityQueue<Pair> mh = new PriorityQueue<>();
        mh.add(new Pair(k,0));

        while(!mh.isEmpty()){
            Pair top = mh.remove();
            if(top.time > time[top.node]) continue;
            for(Pair p : adj.get(top.node)){
                int dist = p.time + time[top.node];
                if(dist<time[p.node]){
                    time[p.node] = dist;
                    mh.add(new Pair(p.node,dist));
                }
            }
        }

        int ans = Integer.MIN_VALUE;
        for(int i=1; i<=n; i++){
            int ele = time[i];
            if(ele==Integer.MAX_VALUE){
                return -1;
            }
            ans = Math.max(ans,ele);
        }
        return ans;
    }

    static void main(String[] args) {
        int[][] times = new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        int n = 4;
        int k = 2;
        print(times);
        System.out.println("n: "+n);
        System.out.println("k: "+k);
        System.out.println("Minimum time : "+networkDelayTime(times,n,k));
    }

    private static void print(int[][] arr) {
        for(int[] a : arr){
            System.out.println(a[0]+", "+a[1]+", "+a[2]);
        }
        System.out.println();
    }
}
