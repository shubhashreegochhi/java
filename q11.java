
import java.util.Scanner;

public class q11 {
     public static void main(String[] args) {
        // int[] arr={13,56,90,78,34,20};
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the  5 element of an array");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<5;i++){
            sum +=arr[i];
            }
        
 System.out.print("sum of array element"+" " +sum);
       
        }  
    }

