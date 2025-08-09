package intro;

import utils.GeneratorUtil;

import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {
        int[] nums = GeneratorUtil.generateRandomArr(40);
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        System.out.println(findLeft(nums, 20));
        System.out.println(findRight(nums, 20));
    }

    /**
     * 返回小于等于target的最右下标
     * @param nums
     * @param target
     * @return
     */
    private static int findRight(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int ans = -1;
        while(left <= right) {
            int mid = left + ((right - left) >> 1);
            if(nums[mid] <= target){
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }

    /**
     * 返回大于target的最左下标
     * @param nums
     * @param target
     * @return
     */
    public static int findLeft(int[] nums, int target){

        int left = 0, right = nums.length - 1;
        int ans = -1;
        while(left <= right){
            int mid = (left + right) / 2;
            if(nums[mid] >= target){
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
