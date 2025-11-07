package th.ac.kmutt.cpe.algorithm.nantakorn.Practice;

import java.util.Scanner;

public class MergeSort { //Algorithm Merge(A[0..p−1], B[0..q−1])
static void merge(int []arr,int left,int mid, int right){
    int n1 = mid - left +1;
    int n2 = right -mid;

    int[] L = new int[n1];
    int[] R = new int [2];
    
    for (int i = 0; i<n1; i++ ) L[i] = arr[left +1];
    for (int j = 0; i<n2; j++) R[j] = arr[mid +1 +j];

    int i=0,j=0,k =left;
    while (i<n1&&j <n2){
        if (L[i] <= R[j]) arr[k++] = L[i++];
        else arr[k++] = R[j++];
    }

    while (i < n1) arr[k++] = L[i++];
    while (j <n2) arr[k++] = R[j++];
}

static void mergeSort(int[] arr, int left, int right){
    if (left < right){
        int mid = (left +right)/2;
        mergeSort(arr,left,mid);
        mergeSort(arr,mid +1,right);
        merge(arr, left, mid, right);
    }
}
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int[] arr = new int[n];
        for (int i =0; i<n; i++) arr[i] = sc.nextInt();

        mergeSort(arr, 0, n-1);
        for (int i = 0; i< n; i++) System.out.print(arr[i] + "");
    }
}