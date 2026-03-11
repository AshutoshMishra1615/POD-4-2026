package POD-4-2026.Shuvam;



import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to weight converter\nChoose your option: \n 1. lb to kg \n 2. kg to lb");
        int option = sc.nextInt();
        if(option == 1){
            System.out.println("Enter your weight");
            int weight = sc.nextInt();
            double w = weight * 0.45;
            System.out.println("Your weight in kg is " + w);
             
        }else if(option == 2){
            System.out.println("Enter your weight");
            int weight = sc.nextInt();
            double w = weight / 0.45;
            System.out.println("Your weight in lb is " + w);
        }
        sc.close();
    }
}
