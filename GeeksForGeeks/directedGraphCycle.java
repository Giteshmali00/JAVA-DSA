import java.util.ArrayList;

public class directedGraphCycle {
    public static boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, boolean[] visPath, int vertex){
        vis[vertex] = true;
        visPath[vertex] = true;
        for(int ele : adj.get(vertex)){
            if(!vis[ele]){
                if(dfs(adj,vis,visPath,ele)) return true;
            }else if(visPath[ele]) return true;
        }
        visPath[vertex] = false;
        return false;
    }
    public static boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        int n = adj.size();
        boolean[] vis = new boolean[n];
        boolean[] visPath = new boolean[n];
        for(int i=0; i<n; i++){
            if(!vis[i]){
                if(dfs(adj,vis,visPath,i)) return true;
            }
        }
        return false;
    }

    static void main(String[] args) {
        int[][] arr = {{1},{2},{0,3},{}};
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        print(arr);
        fillList(arr,adj);
        System.out.println("isCycle? (dfs): "+isCyclic(adj));
    }
    private static void fillList(int[][] arr, ArrayList<ArrayList<Integer>> rooms) {
        for(int[] a : arr){
            ArrayList<Integer> list = new ArrayList<>();
            for(int ele : a){
                list.add(ele);
            }
            rooms.add(list);
        }
    }

    private static void print(int[][] arr) {
        for(int[] a : arr){
            for(int ele : a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
