 class grandparent{
    void function1(){
        System.out.print("hello from grandparent");
    }
 }

class  parent extends grandparent{
    void function2(){
        System.out.print("hello from parent");
    }
 }
class  child extends parent{
    void function3(){
        System.out.print("hello from child");
    }
 }
  public class mli {
    public static void main(String[] args){
        child c1=new child();
        c1.function1();
        c1.function2();
        c1.function3();
    }
}
