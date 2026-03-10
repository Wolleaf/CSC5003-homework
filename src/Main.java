import java.util.Arrays;
import java.util.Random;

public class Main {

    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        int[] nums = { 5, 4, 3, 2, 1 };
        quickSort(nums, 0, nums.length);
        System.out.println(Arrays.toString(nums));

        nums = new int[] {3,2,3,1,2,4,5,5,6};
        System.out.println(quickSelect(nums, nums.length - 4, 0, nums.length));
    }

    private static void quickSort(int[] nums, int left, int right) {
        if (left >= right - 1) {
            return;
        }
        int[] index = partition(nums, left, right);
        quickSort(nums, left, index[0]);
        quickSort(nums, index[1], right);
    }

    private static int quickSelect(int[] nums, int k, int left, int right) {
        int[] index = partition(nums, left, right);
        if (k < index[0]) {
            return quickSelect(nums, k, left, index[0]);
        } else if (k >= index[1]) {
            return quickSelect(nums, k, index[1], right);
        } else {
            return nums[index[0]];
        }
    }

    private static int[] partition(int[] nums, int left, int right) {
        int index = RANDOM.nextInt(left, right);
        int pivot = nums[index];
        swap(nums, left, index);
        int i = left + 1;
        int lt = left;
        int gt = right;
        while (i < gt) {
            if (nums[i] < pivot) {
                lt++;
                swap(nums, i, lt);
                i++;
            } else if (nums[i] > pivot) {
                gt--;
                swap(nums, i, gt);
            } else {
                i++;
            }
        }
        swap(nums, left, lt);
        return new int[] {lt, gt};
    }

    private static void swap(int[] nums, int x, int y) {
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}
