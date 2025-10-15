import java.util.*;
public class bubblesort1 {
    public static void main(String[] args) {
        int[] arr = {20,50,2,5,6,90};
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        //System.out.println("Sorted array: " + Arrays);
        for (int i = 0; i < n; i++) 
        System.out.println(arr[i]);
}
}