import java.util.Scanner;

public class conditional {
    public static void main(String[] args) {
        // int age=19;
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        if(age<18){
            System.out.print("the person is  not eligible for voting");
            
        }else{
             System.out.print("the person is eligible for voting");
        }
        sc.close();
    }
}
