

import java.util.*;
public class calculator {
    int addition(int a,int b){
        return  a+b;
    }
     int substraction(int a,int b){
        return  a-b;
    }
     int multiplication(int a,int b){
        return  a*b;
    }
     int division(int a,int b){
        return  a/b;
    }
      int modulus(int a,int b){
        return  a%b;
    }
    public static void main(String[] args) {
        System.out.print("enter the value of a:");
        System.out.print("enter the value of b:");
        Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
        calculator a1=new calculator();
     
           System.out.print("addition"+a1.addition(a,b));
           System.out.print("substraction"+a1.substraction(a,b));
            System.out.print("multiplication"+a1.multiplication(a,b));
            System.out.print("division"+a1.division(a,b));
             System.out.print("remider"+a1.modulus(a,b));
             sc.close();
        }
    }
    

