import java.util.Arrays;

public class SecondElements {

    public static void main(String[] args) {

        int[] arr = {1,2,4,7,7,5};

        Arrays.sort(arr);

        int n = arr.length;

        int secondSmall = -1;
        int secondLarge = -1;

        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[0]) {
                secondSmall = arr[i];
                break;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] != arr[n - 1]) {
                secondLarge = arr[i];
                break;
            }
        }

        System.out.println("Second Smallest: " + secondSmall);
        System.out.println("Second Largest: " + secondLarge);
    }
}