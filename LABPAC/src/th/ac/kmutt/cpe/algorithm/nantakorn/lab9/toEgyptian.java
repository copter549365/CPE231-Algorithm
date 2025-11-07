package th.ac.kmutt.cpe.algorithm.nantakorn.lab9;

import java.util.Scanner;

public class toEgyptian {

    private static final double EPS = 1e-10;

    public static void egyptianFraction(double nt, double dt) {
        if (Math.abs(nt) < EPS || Math.abs(dt) < EPS) {
            return;
        }

        double whole = nt / dt;
        long wholeInt = Math.round(whole);
        if (Math.abs(whole - wholeInt) < EPS) {
            System.out.print(wholeInt);
            return;
        }

        if (nt > dt) {
            long intPart = (long) Math.floor(nt / dt);
            System.out.print(intPart + " + ");
            double newNt = nt - intPart * dt;
            egyptianFraction(newNt, dt);
            return;
        }

        double div = dt / nt;
        long k = Math.round(div);
        if (Math.abs(div - k) < EPS) {
            System.out.print("1/" + k);
            return;
        }

        long n = (long) Math.ceil(div);
        System.out.print("1/" + n);

        double newNt = nt * n - dt;
        double newDt = dt * n;

        if (Math.abs(newNt) > EPS) {
            System.out.print(" + ");
            egyptianFraction(newNt, newDt);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nt = sc.nextDouble();
        double dt = sc.nextDouble();
        System.out.println(nt + "/" + dt + " is:");
        egyptianFraction(nt, dt);
    }
}
