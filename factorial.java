
import java.util.*;

public class factorial{
    static int  fact(int n){
        if(n==0){
            return 1;
        }else{
            return  n*fact(n-1);

        }
    }
    public static void main(String[] args) {
    System.out.print("enter a number");
    Scanner sc=new  Scanner(System.in);
    int num=sc.nextInt();

    System.out.print("factorial"+fact(num));
    sc.close();
    }
}



// import java.util.Scanner;

// public class factorial{
//      int  fact(int n){
//         if(n==0){
//             return 1;
//         }else{
//             return  n*fact(n-1);

//         }
//     }
//     public static void main(String[] args) {
//     System.out.print("enter a number");
//     Scanner sc=new  Scanner(System.in);
//     int num=sc.nextInt();
    //   factorial f1=new factorial();
//     System.out.print("factorial"+ f1.fact(num));
//     }
// }
