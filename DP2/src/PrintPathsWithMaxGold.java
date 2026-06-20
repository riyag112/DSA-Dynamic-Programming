import java.util.*;
public class PrintPathsWithMaxGold {
    public static class Pair{
        int row;
        int col;
        String psf;
        Pair(int row, int col, String psf){
            this.row = row;
            this.col = col;
            this.psf = psf;
        }
    }
    public static void main(String[] args){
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
        for(int j=n-1; j>=0; j--){
            for(int i=0;i<m;i++){
                if(j==n-1){
                    dp[i][j] = arr[i][j];
                }
                else if(i==0){
                    dp[i][j] = arr[i][j] + Math.max(dp[i][j+1], dp[i+1][j+1]);
                } else if(i==m-1){
                    dp[i][j] = arr[i][j] + Math.max(dp[i][j+1], dp[i-1][j+1]);
                }else{
                    dp[i][j] = arr[i][j] + Math.max(dp[i-1][j+1], Math.max(dp[i][j+1], dp[i+1][j+1]));
                }
            }
        }
        int maxg = Integer.MIN_VALUE;
        for(int i=0;i<m;i++){
            maxg = Math.max(maxg, dp[i][0]);
        }
        System.out.println(maxg);
        ArrayDeque<Pair> que = new ArrayDeque<>();
        for(int i=0;i<m;i++){
            if(dp[i][0] == maxg){
                que.add(new Pair(i, 0, i + ""));
            }
        }
        while(que.size()>0){
            Pair rem = que.removeFirst();
            if(rem.col == n-1) {
                System.out.println(rem.psf);
            } else if(rem.row == 0){
                int g = Math.max(dp[rem.row][rem.col+1], dp[rem.row+1][rem.col+1]);
                if(dp[rem.row][rem.col +1] == g){
                    que.add(new Pair(rem.row, rem.col+1, rem.psf + "d2"));
                }
                if(dp[rem.row+1][rem.col +1] == g){
                    que.add(new Pair(rem.row+1, rem.col+1, rem.psf + "d3"));
                }
            } else if(rem.row == m-1){
                int g = Math.max(dp[rem.row-1][rem.col+1], dp[rem.row][rem.col+1]);
                if(dp[rem.row-1][rem.col +1] == g){
                    que.add(new Pair(rem.row-1, rem.col+1, rem.psf + "d1"));
                }
                if(dp[rem.row][rem.col +1] == g){
                    que.add(new Pair(rem.row, rem.col+1, rem.psf + "d2"));
                }
            } else{
                int g = Math.max(dp[rem.row-1][rem.col+1], Math.max(dp[rem.row][rem.col+1], dp[rem.row+1][rem.col+1]));
                if(dp[rem.row-1][rem.col +1] == g){
                    que.add(new Pair(rem.row-1, rem.col+1, rem.psf + "d1"));
                }
                if(dp[rem.row][rem.col +1] == g){
                    que.add(new Pair(rem.row, rem.col+1, rem.psf + "d2"));
                }
                if(dp[rem.row+1][rem.col+1] == g){
                    que.add(new Pair(rem.row+1, rem.col+1, rem.psf + "d3"));
                }
            }
        }
    }
}
