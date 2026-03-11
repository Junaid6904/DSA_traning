import java.util.Scanner;

public class MaxMarksSemester {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int semesters = sc.nextInt();

        for (int i = 1; i <= semesters; i++) {

            int subjects = sc.nextInt();
            int max = -1;

            for (int j = 0; j < subjects; j++) {

                int mark = sc.nextInt();

                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid Mark");
                    return;
                }

                if (mark > max)
                    max = mark;
            }

            System.out.println("Max in semester " + i + " = " + max);
        }

    }
}