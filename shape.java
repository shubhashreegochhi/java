public class shape {
    void draw(){
        System.out.print("draw any shape");

    }
}
class circle extends shape{
    void draw(){
        System.out.print("draw a circle");
    }
}
class sqare extends shape{
    void draw(){
        System.out.print("draw a square");
    }
}
public static void main(String[] args){
    shape s1;
    s1=new circle();
    s1.draw();
    s1=new square();
    s1.draw();
}

