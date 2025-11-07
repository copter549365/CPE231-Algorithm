package th.ac.kmutt.cpe.algorithm.nantakorn.lab6.searching;

public class Item {
    private final int w, h;
    private final String id;

    public Item(String id, int w, int h) {
        this.id = id;
        this.w = w;
        this.h = h;
    }

    public int getW() {
        return w;
    }

    public int getH() {
        return h;
    }

    public String getId() {
        return id;
    }

    public int area() {
        return w * h;
    }
}
