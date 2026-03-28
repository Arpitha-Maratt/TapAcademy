package main.resources.companyquestions;

import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N= scanner.nextInt();
        int[] arr = new int[N];

        for(int i=0;i<N;i++){
            arr[i] = scanner.nextInt();
        }

       long actualSum =0;
        long expectedSum = (long) (N+1) * (N+2) /2;

        for(int i=0;i<N;i++){
            actualSum += arr[i];
        }

        System.out.println(expectedSum - actualSum);
    }
}
