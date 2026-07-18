public class animal {
    void move(){
        System.out.println("animals move from one place to another");
    }

}
class  elephant extends animal{
    void  eat(){
         System.out.println("elephant eats sugarcane");
    }
}
public static void main(String[] args){
    elephant e1=new elephant();
    e1.move();
    e1.eat();
}
