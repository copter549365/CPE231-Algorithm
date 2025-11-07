package th.ac.kmutt.cpe.algorithm.nantakorn.lab6.sorting;

import java.util.ArrayList;

public interface SortStrategy<T extends Comparable<T>> {
    void sort(ArrayList<T> list);
}
