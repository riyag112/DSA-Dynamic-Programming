import java.util.*;
public class PrintAllPathsWithMinimumJumps {
    public static class Pair{
        int i; // index
        int s; // Size of jump allowed
        int j; // No of jumps to reach destination
        String psf;

        Pair(int i, int s, int j, String psf){
            this.i = i;
            this.s = s;
            this.j = j;
            this.psf = psf;
        }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Integer[] dp = new Integer[n];
        dp[n-1] = 0;
        for(int i=n-2; i>=0; i--){
            int min = Integer.MAX_VALUE;
            for(int j=1; j<=arr[i] && i+j<n; j++){
                if(dp[i+j] != null && dp[i+j] < min){
                    min = dp[i+j];
                }
            }
            if(min != Integer.MAX_VALUE){
                dp[i] = 1+min;
            }
        }
        System.out.println(dp[0]);
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        queue.add(new Pair(0, arr[0], dp[0], 0 + ""));

        while(queue.size() > 0){
            Pair rem = queue.removeFirst();
            if(rem.j ==0){
                System.out.println(rem.psf);
            }
            for(int j=1; j<=rem.s && rem.i+j < n; j++){
                int ci = rem.i + j;
                if(dp[ci] != null && dp[ci] == rem.j - 1){
                    queue.add(new Pair(ci, arr[ci], dp[ci], rem.psf + "->" + ci));
                }
            }
        }

    }
}
