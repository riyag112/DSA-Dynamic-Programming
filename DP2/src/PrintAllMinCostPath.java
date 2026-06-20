import java.util.*;
public class PrintAllMinCostPath {
    private static class Pair{
        String psf;
        int row;
        int col;

        public Pair(String psf, int row, int col){
            this.psf = psf;
            this.row = row;
            this.col = col;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int[][] dp = new int[m][n];
        for(int i=m-1; i>=0; i--){
            for(int j=n-1; j>=0; j--){
                if(i==m-1 && j==n-1){
                    dp[i][j] = arr[i][j];
                } else if(i==m-1){
                    dp[i][j] = arr[i][j] + dp[i][j+1];
                } else if(j==n-1){
                    dp[i][j] = arr[i][j] + dp[i+1][j];
                } else{
                    dp[i][j] = arr[i][j] + Math.min(dp[i][j+1], dp[i+1][j]);
                }
            }
        }
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        queue.add(new Pair("", 0, 0));
        while(queue.size() > 0){
            Pair rem = queue.removeFirst();
            if(rem.row==m-1 && rem.col == n-1){
                System.out.println(rem.psf);
            } else if(rem.row == m-1){
                queue.add(new Pair(rem.psf + "H", rem.row, rem.col+1));
            } else if(rem.col == n-1){
                queue.add(new Pair(rem.psf + "V", rem.row + 1, rem.col));
            } else{
                if(dp[rem.row][rem.col+1] < dp[rem.row+1][rem.col]){
                    queue.add(new Pair(rem.psf + "H", rem.row, rem.col+1));
                } else if(dp[rem.row][rem.col+1] > dp[rem.row+1][rem.col]){
                    queue.add(new Pair(rem.psf + "V", rem.row +1, rem.col));
                }else{
                    queue.add(new Pair(rem.psf + "H", rem.row, rem.col+1));
                    queue.add(new Pair(rem.psf + "V", rem.row +1, rem.col));
                }
            }
        }

    }
}