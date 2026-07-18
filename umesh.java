interface A{
    void display();
 }
 interface B{
    void show();
 }
 class C implements  A,B{
     public void display(){
        System.out.println("good morning");
    }
     public void show(){
        System.out.println("good night");
    }
 }
public class umesh {
    public static void main(String[] args) {
        C c1=new C();
        c1.display();
        c1.show();
    }
    
}
