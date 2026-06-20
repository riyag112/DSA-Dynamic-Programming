import java.util.Scanner;

public class PartitionIntoSubsets {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int ans = partition(n, k);
        System.out.println(ans);


    }
    public static int partition(int n, int k){
        if(n < k || n==0 || k==0){
            return 0;
        }
        else if(n==k || k==1){
            return 1;
        }
        int[][] dp = new int[k+1][n+1];
        for(int t=1; t<=k; t++){
            for(int p=1; p<=n; p++){
                if(p<t){
                    dp[t][p] = 0;
                }
                else if(t==p){
                    dp[t][p] = 1;
                }
                else{
                    dp[t][p] = dp[t-1][p-1] + (dp[t][p-1] * t);
                }
            }
        }
        return dp[k][n];
    }
}
