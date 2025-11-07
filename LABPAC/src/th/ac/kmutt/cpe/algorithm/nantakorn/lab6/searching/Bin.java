package th.ac.kmutt.cpe.algorithm.nantakorn.lab6.searching;

import java.util.*;

public class Bin {
    private final double W, H;
    private double  used;
    private List<Item> items;

    public Bin(double W, double  H) {
        this.W = W;
        this.H = H;
        this.used = 0;
        this.items = new ArrayList<>();
    }

    public boolean add(Item it) {
        if (used + it.area() <= W * H) {
            items.add(it);
            used += it.area();
            return true;
        }
        return false;
    }

    public double remaining() { return W * H - used; }
    public List<Item> getItems() { return items; }
}