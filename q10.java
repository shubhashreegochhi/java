import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        // int[] arr={13,56,90,78,34,20};
         int[] arr=new int[6];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the  6 element of an array");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        for(int i=1;i<6;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("largest element in array is:"+" "+max);
       
         
    }
}
