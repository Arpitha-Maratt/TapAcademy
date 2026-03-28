package main.resources.companyquestions;

import java.util.Scanner;

public class FibonaccieSeries {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        int firstNum = 0;
        int secondNum = 1;

        if(number >=1){
            System.out.print(firstNum + " ");
        }

        if(number >=2){
            System.out.print(secondNum +" ");
        }

        for(int i=3;i<=number;i++){
            int thirdNumber = firstNum + secondNum;
            System.out.print(thirdNumber+ " ");
            firstNum = secondNum;
            secondNum = thirdNumber;
        }

    }
}
