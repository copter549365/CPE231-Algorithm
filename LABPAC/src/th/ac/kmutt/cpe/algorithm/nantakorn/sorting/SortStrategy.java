package th.ac.kmutt.cpe.algorithm.nantakorn.sorting;

import java.util.ArrayList;

public interface SortStrategy<T extends Comparable<T>> {
    public void sort(ArrayList<T> list);

}
