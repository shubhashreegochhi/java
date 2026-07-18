
import java.util.Scanner;

public class q13 {
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("enter a number");
       int num=sc.nextInt();
   System.out.println("multiplication table for"+num);
    for(int i=10;i>=1;i--){
        System.out.println(num+" "+"*"+" "+i+" "+"="+num*i);
    }
   } 
}
