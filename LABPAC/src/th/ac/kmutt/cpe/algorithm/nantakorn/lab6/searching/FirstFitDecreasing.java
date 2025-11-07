package th.ac.kmutt.cpe.algorithm.nantakorn.lab6.searching;

import java.util.*;

public class FirstFitDecreasing {
    public List<Bin> pack(List<Item> items, int binW, int binH) {
        // ขนาดของที่จะบรรจุเรียงจากใหญ่ไปเล็ก
        items.sort((a, b) -> Integer.compare(b.area(), a.area()));

        List<Bin> bins = new ArrayList<>();

        // First Fit Decreasing
        for (Item it : items) {
            boolean placed = false;
            for (Bin b : bins) {
                if (b.add(it)) {
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                Bin nb = new Bin(binW, binH);
                nb.add(it);
                bins.add(nb);
            }
        }
        return bins;
    }
}
