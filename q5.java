
import java.util.Scanner;

public class q5 {
    static int factorial(int n){
        if (n==0){
            return 1;

        }
        else{
            return n*factorial(n-1);

        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a number");
        int num=sc.nextInt();
        System.out.print("factorial of a number is"+" "+factorial(num));
    }
}
