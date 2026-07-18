
 import java.util.ArrayList;
  import java.util.Collections;
public class maxarraylist {
public static void main(String args[]){
    ArrayList<Integer> list = new ArrayList<>();
        list.add(19);
        list.add(90);
        list.add(30);
        list.add(43);
        list.add(50);
    int max=Collections.max(list);
System.out.println("array elements"+max);

    }
}   
