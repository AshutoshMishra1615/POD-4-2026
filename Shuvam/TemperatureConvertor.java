package POD-4-2026.Shuvam ;


import java.util.Scanner;

public class TemperatureConvertor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature : ");
        double temp = sc.nextDouble();
        System.out.println("Convert to Centrighrate or Farhenheit ?( C or F)");
        String unit = sc.next().toUpperCase();
        double newTemp = (unit.equals("C")) ? ((temp - 32) * 5 /9) : ((temp * 5 / 9) + 32);
        System.out.println("The new temperature is:  " + newTemp);

    }
}
