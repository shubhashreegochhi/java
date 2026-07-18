import java.util.*;
class circle {
    int radius;
     circle(){
        radius=1;
     }

    public circle(int radius) {
        this.radius = radius;
    }

    int area(){
        System.out.print("area")+(3.14*radius*radius);
    }
}
public static void main(string[] args){
    circle c1=new circle();
    circle c2=new circle(3);

    c1.area();
    c2.area();

}
