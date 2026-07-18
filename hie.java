class animal{
    void sound(){
        System.out.println("animal makes sound");
    }
}
class  dog extends animal{
    void bark(){
        System.out.println("dog barks");
    }
}
class  cat extends animal{
    void meows(){
        System.out.println("cat meows");
    }
}
 
public class hie {
    public static void main(String[] args) {
        dog d1=new dog();
        cat c1=new cat();
        d1.sound();
        d1.bark();
        c1.sound();
        c1.meows();
    }
}
