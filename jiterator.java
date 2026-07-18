
import java.util.ArrayList;
import java.util.Iterator;

public class jiterator {
    public static void main(String[] args){
  ArrayList<String> names = new ArrayList<>();
       names.add("gochhi");
         names.add("uyr");
           names.add("gcut");
             names.add("abc");
      Iterator<String> it=names.iterator();
     System.out.println("iterating the loop");
     while (it.hasNext()) {
       String name =  it.next();
       System.out.println(name);
         
     }

    }
}
