
public class LinearSearch {

    public int linearSearch(int nums[], int target) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int nums[] = {2, 3, 4, 5, 3};
        int target = 3;

        LinearSearch obj = new LinearSearch();

        int result = obj.linearSearch(nums, target);

        System.out.println("Target found at index: " + result);
    }
}
