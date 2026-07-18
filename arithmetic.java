
import java.util.Scanner;

public class arithmetic {
    public static void main(String[] args) {
        System.out.println("enter the value of a:");
         Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
        System.out.println("enter the value of b:");
       
        int b=sc.nextInt();
         int sum=a+b;
         int sub=a-b;
         int mul=a*b;
         float div=a/b;
           int rem=a%b;
           System.out.println("addition"+" "+sum);
           System.out.println("substraction"+" "+sub);
            System.out.println("multiplication"+" "+mul);
            System.out.println("division"+" "+div);
             System.out.println("remider"+" "+rem);
             sc.close();
        }
    }

