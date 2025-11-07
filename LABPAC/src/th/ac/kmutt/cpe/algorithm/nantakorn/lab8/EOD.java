package th.ac.kmutt.cpe.algorithm.nantakorn.lab8;

import java.util.Scanner;

public class EOD{
    private int n;
    private int[] power;
    private int [] dp;

public EOD(int n, int[]power){
    this.n = n;
    this.power = power;
    this.dp = new int[n+2];
}

public void solve(){
    for (int i = n; i >=1; i--){
        int take = 1 + power[i];
        int next = i + power[i]+1;

        if (next <=n) take += dp[next];
        dp[i] = Math.max(dp[i+1],take);
    }
}
public int getMaxArea(){
    return dp[1];
}

    public static void main(String[] args) {
      Scanner sc =new Scanner (System.in);
      int n = sc.nextInt();
        int[] B = new int [n+1];
        for (int i = 1; i <= n; i++){
            B[i] = sc.nextInt();
        }
        EOD solver = new EOD(n,B);
        solver.solve();
        System.out.println(solver.getMaxArea());
    }

}
