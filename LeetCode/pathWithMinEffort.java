import java.util.Arrays;
import java.util.PriorityQueue;

public class pathWithMinEffort {
    public static class Triplet implements Comparable<Triplet>{
        int row;
        int col;
        int effort;
        Triplet(int row, int col, int effort){
            this.row = row;
            this.col = col;
            this.effort = effort;
        }

        public int compareTo(Triplet t){
            return this.effort - t.effort;
        }
    }
    public static int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] ans = new int[m][n];
        for(int i=0; i<m; i++)
            Arrays.fill(ans[i],Integer.MAX_VALUE);
        ans[0][0] = 0;
        PriorityQueue<Triplet> pq = new PriorityQueue<>();
        pq.add(new Triplet(0,0,0));
        int[] r = {-1,0,1,0};
        int[] c = {0,1,0,-1};
        while(!pq.isEmpty()){
            Triplet t = pq.remove();
            int row=t.row, col=t.col, prevEffort=t.effort;
            if(row==m-1 && col==n-1) break;
            if(ans[row][col]>=prevEffort){
                for(int i=0; i<=3; i++){
                    int newRow = row+r[i], newCol = col+c[i];
                    if(newRow<0 || newCol<0 || newRow>m-1 || newCol>n-1)
                        continue;
                    int e = Math.abs(heights[row][col] - heights[newRow][newCol]);
                    int effort = Math.max(prevEffort,e);
                    if(effort < ans[newRow][newCol]){
                        ans[newRow][newCol] = effort;
                        pq.add(new Triplet(newRow,newCol,effort));
                    }
                }
            }
        }
        return ans[m-1][n-1];
    }

    static void main(String[] args) {
        int[][] heights = new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        print(heights);
        System.out.println("Minimum Effort: "+minimumEffortPath(heights));
    }

    private static void print(int[][] arr) {
        for(int[] a : arr){
            for(int ele : a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
