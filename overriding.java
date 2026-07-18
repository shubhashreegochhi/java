


 class vehicle{
    void move(){
        System.out.print("vehicle is use for transportation");
    }
 }
class car extends vehicle{
    void move(){
        System.out.print("car is running");
    }

class bus extends vehicle{
    void move(){
        System.out.print("bus is running");
    }

}
}
 public class overriding {
    public static void main(String[] args) {
        vehicle v1;
      
        v1 = new car();
        v1.move();

        v1 = new bus();
        v1.move();
}
 }
