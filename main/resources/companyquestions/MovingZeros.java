package main.resources.companyquestions;

import java.util.Scanner;

public class MovingZeros{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] arr = new int[n];

        //input of array element
        for(int i =0;i<n;i++){
            arr[i] = scanner.nextInt();
        }

        // start index
        int index =0;

        //logic
       for(int i=0;i<n;i++){
           if(arr[i] !=0){
               arr[index++]=arr[i];
           }
        }

       // if index is less than 0 its negative
        while (index < 0){
            arr[index++] = 0;
        }

        //output
        for(int i=0;i<n;i++){
            System.out.print(arr[i] +" ");
        }

scanner.close();
    }
}
