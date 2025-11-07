package th.ac.kmutt.cpe.algorithm.nantakorn.Practice;
import java.util.*;
public class QuickSelect {
 static int partition(int[]arr,int left,int right){
    int pivot = arr[right];
    int i = left-1;
    for (int j = left; j < right; j++){ //for j ← 0 to n-2 do
        if(arr[j]<=pivot){ //if A[j] ≤ pivot then
            i++; // i ← i + 1
            //swap A[i] and A[j]
            int temp = arr[i];
            arr[i] = arr[j]; 
            arr[j] = temp;
        }
    }
    //swap A[i+1] and A[n-1]
    int temp = arr[i+1];
    arr[i+1] = arr[right];
    arr[right] = temp;
    return i+1;
 }
 static int quickSelect(int[]arr,int left, int right,int k){
    if(left==right) return arr[left];
    int pivotIndex = partition(arr, left, right);
    if( pivotIndex == k)return arr[pivotIndex];
    else if (pivotIndex > k) return quickSelect(arr, left, pivotIndex - 1, k);

    else return quickSelect(arr,pivotIndex+1,right,k);
 }

 public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
int k = sc.nextInt();


    int result = quickSelect(arr,0,n-1,k-1);
    System.out.println(result);
 }
}
