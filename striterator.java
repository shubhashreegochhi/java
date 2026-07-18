import java.util.ArrayList;
import java.util.Iterator;

public class striterator {
     public static void main(String[] args){
  ArrayList<String>arr=new ArrayList<>();
  arr.add("mango");
   arr.add("banana");
    arr.add("guava");
     arr.add("pineapple");
      arr.add("grapes");
      Iterator<String> it=arr.iterator();
     System.out.println("iterating the loop");
     while (it.hasNext()) {
       String elem =  it.next();
       System.out.println(elem);
         
     }

    }
}
