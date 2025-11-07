package th.ac.kmutt.cpe.algorithm.nantakorn.lab5;

public class FeeRange implements Comparable<feeRange> {
    private int maxWeight;
    private int cost;

    public feeRange(int maxWeight, int cost) {
        this.maxWeight = maxWeight;
        this.cost = cost;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public int getCost() {
        return cost;
    }

    @Override
    public int compareTo(feeRange other) {
        return Integer.compare(this.maxWeight, other.maxWeight);
    }

    @Override
    public String toString() {
        return "maxWeight=" + maxWeight + ", cost=" + cost;
    }
}
