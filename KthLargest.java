import java.util.PriorityQueue;

public class KthLargest {

    public static void main(String[] args) {

        int[] nums = {3,2,1,5,6,4};
        int k = 2;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : nums) {

            pq.add(num);

            if (pq.size() > k)
                pq.poll();   // remove smallest
        }

        System.out.println("Kth Largest Element: " + pq.peek());
    }
}