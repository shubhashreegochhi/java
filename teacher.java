public class teacher {
    int age;
    double salary;

    public teacher() {
        age=25;
        salary=65000;
    }
     
}
class  student extends teacher{
    string name;
    string department;

    public student() {
        name="shubha";
        deparment="BCA";
    }
    
}
class TA extends teacher{
    void display(){
        System.out.println("name"+name+"department"+department+"age"+age+"salary"+salary);
    }
}
public static void main(String[] args){
    TA t1=new TA();
    t1.display();
}
