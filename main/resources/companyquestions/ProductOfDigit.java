package main.resources.companyquestions;

import java.util.Scanner;

public class ProductOfDigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       int N = scanner.nextInt();
       long product = 1;

       while(N > 0){
           int digit = N % 10;
           product *= digit;
           N /=10;
       }
        System.out.println(product);
    }

}
