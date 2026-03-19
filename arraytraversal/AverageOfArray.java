package arraytraversal;

import java.util.Scanner;

public class AverageOfArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            int n = scanner.nextInt();
            long sum = 0;


            for (int i = 0; i < n; i++) {
                sum += scanner.nextLong();
            }

            double avg = (double)sum / n;
            System.out.printf("%.2f\n", avg);
        }
        scanner.close();
    }
}
