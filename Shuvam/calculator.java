package POD-4-2026.Shuvam ;


import java.util.Scanner;

public class calculator {
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the operator : ");
    String operator = sc.next();
    System.out.print("Enter input 1 : ");    
    double input1 = sc.nextDouble();  
    System.out.print("Enter input 2 : ");
    double input2 = sc.nextDouble();
    double result;
    switch (operator) {
        case "+" -> result = input1 + input2;
        case "-" -> result = input1 - input2;
        case "*" -> result = input1 * input2;
        case "/" -> result = input1 / input2;
        case "^" -> result = Math.pow(input1, input2);
        case "%" -> result = input1 + input2;
       
        default -> result = 0;
    }
    System.out.print("The result of the operation is "+ result);

  }    
}
