
import java.util.*;
class account{
 int balance;
    account() {
        balance=50000;
    }

   
}
class savings extends account{
    void show_balance(){
        System.out.println("balance"+balance);
    }
}

public static void main(String[] args){
   
    account a1=new account();
    savings s1=new savings();
    s1.show_balance();
}

