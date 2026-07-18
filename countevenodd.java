
import java.util.Scanner;

public class countevenodd {
public static void main(String[] args) {
        
    // int[] arr={12,45,67,89,42,90,28,85};
    int[] arr=new int[10];
Scanner sc=new Scanner(System.in);
System.out.print("enter the array elements");
    for(int i=0;i<10;i++){
        arr[i]=sc.nextInt();
    }

    int evencount=0;
    int oddcount=0;
    for(int i=0 ;i<8;i++){
        if(arr[i]%2==0){
            evencount++;
        }
    }    
System.out.print("even numbers:"+evencount);


    for(int i=0 ;i<8;i++){
        if(arr[i]%2!=0){
            oddcount++;
        }
    
    } 
System.out.print(" odd numbers:"+oddcount);

}
}
