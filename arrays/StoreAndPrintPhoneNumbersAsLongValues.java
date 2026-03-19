package arrays;

import java.util.Scanner;

public class StoreAndPrintPhoneNumbersAsLongValues {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        long[] phoneNum = new long[n];

        for(int i=0;i<n;i++){
            phoneNum[i]=scanner.nextLong();
        }

        for(int i=0;i<n;i++){
            System.out.println("Phone numbers are: "+phoneNum[i]);
        }
    }
}
