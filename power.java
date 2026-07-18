
import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
       int result=n*n;
        for(int i=1;i<=8;i++){
            result*=n;
             
        }
        
     

   System.out.print("power of a number"+ result);
   sc.close();
    }
   
}

