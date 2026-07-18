import java.util.Scanner;
public class q12 {
    public static void main(String[] args) {
        
    int[] arr={12,45,67,89,87,90,31};
    Scanner sc=new Scanner(System.in);
    System.out.print("enter the number you want to search:");
    int key=sc.nextInt();
    for(int i=0;i<7;i++){
        if(key==arr[i]){
            System.out.print("the element is present in"+" " +i +" "+"index");
        }
    
        
    }
}
}
