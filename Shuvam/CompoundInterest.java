package POD-4-2026.Shuvam ;


import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENter the amount you wanna deposit : ");
        double deposit = scanner.nextDouble();
        System.out.print("How many years u want that to remain in bank :");
        int years = scanner.nextInt();
        System.out.print("Enter the interest rate :");
        Double rate = scanner.nextDouble() / 100;
        System.out.print("Enter no. of times u want it to compound each year :");
        int t = scanner.nextInt();

        Double amount;
        amount =  deposit * Math.pow(1+rate/t, years* t);
        scanner.close();
        System.out.printf("The amount u will be getting is $ %.10f",amount);
        
    }
}
