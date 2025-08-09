package intro;

import java.util.Arrays;

public class SortingAlgorithm {
    public static void main(String[] args) {

        int[] arr = new int[]{61, 32, 54, 24, 6, 24, 33, 67, 2, 34, 5, 6, 253, 76};

        //selection
        System.out.println("选择排序");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1;  j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int tmp = arr[i];
                    arr[j] = arr[i];
                    arr[i] = tmp;
                }
                System.out.println(Arrays.toString(arr));
            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("冒泡排序");
        arr = new int[]{61, 32, 54, 24, 6, 24, 33, 67, 2, 34, 5, 6, 253, 76};
        //bubble
        for (int i = arr.length - 1; i > 0 ; i--) {
            for (int j = 0; j < arr.length; j++) {
                if(arr[i] < arr[j]){
                    swap(arr,i,j);
                }
                System.out.println(Arrays.toString(arr));
            }
        }

        System.out.println("插入排序");
        arr = new int[]{61, 32, 54, 24, 6, 24, 33, 67, 2, 34, 5, 6, 253, 76};
        for (int i = 1; i < arr.length; i++) {
            for (int j = i - 1; j >= 0 && arr[j] > arr[j+1]; j--) {
                swap(arr,j,j+1);
            }
            System.out.println(Arrays.toString(arr));
        }
    }

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
