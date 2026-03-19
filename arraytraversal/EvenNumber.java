package arraytraversal;

import java.util.Scanner;

public class EvenNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        for(int i=0;i<numbers.length;i++){
            numbers[i]=scanner.nextInt();
        }

        for(int i=0;i<numbers.length;i++) {
            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i]);
            }
        }
        scanner.close();
    }
}
