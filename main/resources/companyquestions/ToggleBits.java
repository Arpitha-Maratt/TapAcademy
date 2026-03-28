package main.resources.companyquestions;

import java.util.Scanner;

public class ToggleBits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n= scanner.nextInt();

        //logic
        int numBits = Integer.toBinaryString(n).length();
        int mask = ( 1 << numBits)-1;
        int result = n^mask;


        System.out.println(result);
    }
}
