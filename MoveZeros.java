public class MoveZeros {

    public static void main(String[] args) {

        int[] nums = {0,1,0,3,12};

        int pos = 0;

        // move non-zero elements
        for (int num : nums) {
            if (num != 0)
                nums[pos++] = num;
        }

        // fill remaining positions with zero
        while (pos < nums.length)
            nums[pos++] = 0;

        for (int num : nums)
            System.out.print(num + " ");
    }
}