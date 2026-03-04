import java.util.*;
class PrimeNumber{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n=sc.nextInt();
        int i;
        if(n<=1){
            System.out.println(n+" is not prime.");
        }
        else{
            for(i=2;i<=n/2;i++){
                if(n % i == 0){
                    System.out.println(n+" is not prime.");
                    break;
                }
            }
            if(i>n/2){
                System.out.println(n+" is prime.");
            }
        }
    }
}