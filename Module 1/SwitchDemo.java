import java.util.*;
class SwitchDemo{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        switch(n/10){
            case 9:
                System.out.println("Grade A");
                break;
            case 8:
                System.out.println("Grade B");
                break;
            case 7:
                System.out.println("Grade C");
                break;
            case 6:
                System.out.println("Grade D");
                break;
            case 5:
                System.out.println("Grade E");
                break;
            case 4:
                System.out.println("Grade F");
                break;
        default:
            System.out.println("Invalid Choice");
        }
    }
}