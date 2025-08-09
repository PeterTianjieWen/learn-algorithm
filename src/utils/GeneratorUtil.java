package utils;

public class GeneratorUtil {

    /**
     *
     * @param n length of array you wise to generate
     * @return
     */
    public static int[] generateRandomArr(int n){
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int) (Math.random() * n);
        }
        return arr;
    }
}
