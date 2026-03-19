package arrays;

import java.util.Scanner;

public class EmployeeWorkHoursInA2DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int employee= scanner.nextInt();
        int days=scanner.nextInt();

        int[][] hours = new int[employee][days];
        for(int i=0;i<employee;i++){
            for(int j=0;j<days;j++){
                hours[i][j]=scanner.nextInt();
            }
        }
        for(int i=0;i<employee;i++){
            for(int j=0;j<days;j++){
                System.out.print(hours[i][j]+" ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
