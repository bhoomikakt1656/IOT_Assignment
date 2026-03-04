import java.util.*;
class Factorial{
    static long factorial(int n) {
        if (n == 0 || n == 1)   
            return 1;
        else
            return n * factorial(n - 1);  
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        if (num < 0) {
            System.out.println("No factorial for negative numbers.");
        } else {
            System.out.println("Factorial of " + num + " is: " + factorial(num));
        }
    }
}