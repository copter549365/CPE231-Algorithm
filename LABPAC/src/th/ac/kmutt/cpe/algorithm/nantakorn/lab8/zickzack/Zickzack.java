package th.ac.kmutt.cpe.algorithm.nantakorn.lab8.zickzack;

import java.util.Scanner;

class ZigzagSolver{
    int n;
    int[]x,up,down;
    
    ZigzagSolver(int n, int[]x){
        this.n = n;
        this.x = x;
        this.up = new int[n+1];
        this.down = new int[n+1];
    }
    void solve(){
        for (int i = 1; i<= n; i++){
            up[i] = 1;
            down[i] = 1;
            for (int j = 1; j<i; j++){
                if (x[j] < x[i])
                    up[i] = Math.max(up[i],down[j]+1);
                else if(x[j]>x[i])
                    down[i] = Math.max(down[i],up[j]+1);
            }
        }
    }
    void printResult(){
        for(int i = 1; i<= n; i++) System.out.print(up[i] + (i< n? "":""));
            System.out.println();
            for (int i =1; i<=n; i++) System.out.print(down[i]+(i < n ? "":""));
            System.out.println();
        }
    }


public class Zickzack {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n+1];
        for(int i = 1; i <=n; i++)x[i] = sc.nextInt();

        ZigzagSolver solver = new ZigzagSolver(n,x);
        solver.solve();
        solver.printResult();

    }
}
