package th.ac.kmutt.cpe.algorithm.nantakorn.searching;

import java.util.ArrayList;

import th.ac.kmutt.cpe.algorithm.naphat.Lab5_Strategies_Fee.FeeRange;

public class BinarySearchFee implements SearchStrategy<FeeRange> {
    @Override
    public int search(ArrayList<FeeRange> list, FeeRange target) {
        int left = 0;
        int right = list.size() - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            FeeRange midValue = list.get(mid);

            if (target.getMaxWeight() <= midValue.getMaxWeight()) {
                ans = mid;        
                right = mid - 1; 
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
