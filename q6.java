
import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println(".enter a positive number");
        int num=sc.nextInt();
      
            for(int i=2;i<num+1;i++){
             if(num%i==0){
               System.out.println("the number is  not prime number");    
            }
             else{
                     System.out.println("the nnumber is  prime number");  
            }
          }
   
        
    }
}

