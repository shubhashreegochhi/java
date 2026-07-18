
import java.util.Scanner;

public class fibonacci {
 public static  void main (String[] args) { 
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int num1=0;
int num2=1;
System.out.println(num1+" "+num2);

for(int i=2;i<n;i++){
int sum=num1+num2;
  System.out.println(" "+sum);
  num1=num2;
  num2=sum;
   sc.close(); 
}


 }
}
