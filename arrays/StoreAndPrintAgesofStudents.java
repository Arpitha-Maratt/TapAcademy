package arrays;

import java.util.Scanner;

public class StoreAndPrintAgesofStudents {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int[] ages = new int[n];

        for(int i=0;i<n;i++){
            ages[i]= scanner.nextInt();
        }

        for(int i=0;i<ages.length;i++){
            System.out.println("Student: "+(i+1)+" age is: "+ages[i]);
        }

    }
}
