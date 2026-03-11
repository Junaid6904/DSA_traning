public class FindDuplicate {

    public static void main(String[] args) {

        int[] nums = {1,3,4,2,2};

        int slow = nums[0];
        int fast = nums[0];

        // detect cycle
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        fast = nums[0];

        // find duplicate
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        System.out.println("Duplicate Number: " + slow);
    }
}