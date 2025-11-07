package th.ac.kmutt.cpe.algorithm.nantakorn.Practice;
import java.util.Scanner;

public class PancakeSort {

    static void flip(int[] arr, int k){
        for (int i =0, j=k; i< j; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

        }
    }
    static void pancakeSort(int[]arr){
        for (int size = arr.length; size > 1; size--){
            int maxIndex = 0;
            for(int i = 1; i < size; i++){
                if(arr[i] > arr[maxIndex]){
                    maxIndex = i;
                }
            }
            if (maxIndex != size -1){
                flip(arr,maxIndex);
                flip(arr,size -1);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0; i<n; i++) arr[i] = sc.nextInt();

        pancakeSort(arr);
        for(int i =0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
