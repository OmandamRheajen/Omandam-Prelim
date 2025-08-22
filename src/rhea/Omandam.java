package rhea;

import java.util.Scanner;


public class Omandam {
  
    public class DailyPayCalculator {
    
}
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter price of item: "); 
        double hourlyWage = scanner.nextDouble();

        System.out.print("Enter quantity: ");
        int hoursWorked = scanner.nextInt();

        double totalDailyPay = hourlyWage * hoursWorked;

        System.out.printf("Total Amount: %.2f%n", totalDailyPay);

        scanner.close();
    }
}
    

