
class student {   
    String name;
    int rollno;

    student(String n,int r){
        name=n;
        rollno=r;
    }
    void display(){
        System.out.print("name"+"="+name+" "+"rollno"+"= "+rollno);
    }
    // public class Main{
     public static void main(String[] args){
        student s1=new student("shubha",21);
        s1.display();
    }
    }


