package th.ac.kmutt.cpe.algorithm.nantakorn.lab4;

import java.util.ArrayList;
import java.util.Scanner;
import th.ac.kmutt.cpe.algorithm.nantakorn.searching.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;

        String beadString = sc.next();
        int beadLength = beadString.length();
        ArrayList<Character> beadChar = new ArrayList<>();
        for (int i = 0; i < beadLength; i++) {
            beadChar.add(beadString.charAt(i));
        }

        char key1 = sc.next().charAt(0);
        char key2 = sc.next().charAt(0);

        SearchContext<Character> solver = new SearchContext<Character>(new LinearSearch<>());
        int p = sc.nextInt();

        ArrayList<Integer> key1Indexes = new ArrayList<>();
        ArrayList<Integer> key2Indexes = new ArrayList<>();
        ArrayList<Character> tempBead1 = new ArrayList<>(beadChar);
        ArrayList<Character> tempBead2 = new ArrayList<>(beadChar);
        int offset = 0;
        while (true) {
            int idx1 = solver.executeSearch(tempBead1, key1);
            if (idx1 == -1)
                break;
            key1Indexes.add(offset + idx1);
            for (int i = 0; i <= idx1; i++)
                tempBead1.remove(0);
            offset += idx1 + 1;
        }
        offset = 0;
        while (true) {
            int idx2 = solver.executeSearch(tempBead2, key2);
            if (idx2 == -1)
                break;
            key2Indexes.add(offset + idx2);
            for (int i = 0; i <= idx2; i++)
                tempBead2.remove(0);
            offset += idx2 + 1;
        }

        for (int i = 0; i < key1Indexes.size(); i++) {
            for (int j = 0; j < key2Indexes.size(); j++) {
                if (key2Indexes.get(j) - key1Indexes.get(i) + 1 >= p) {
                    count += 1;
                }
            }
        }

        System.out.println(beadChar);
        System.out.println(key1Indexes);
        System.out.println(key2Indexes);
        System.out.println(count);
        sc.close();
    }
}
