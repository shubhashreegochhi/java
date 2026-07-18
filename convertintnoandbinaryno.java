import java.util.Scanner;

public class convertintnoandbinaryno {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        String binary = Integer.toBinaryString(num);
        System.out.println("The binary representation of " + num + " is: " + binary);
    }
}
