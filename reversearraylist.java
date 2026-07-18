import java.util.ArrayList;
import java.util.Collections;
public class reversearraylist{
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
          list.add(16);
        list.add(60);
        list.add(20);
        list.add(67);
        list.add(18);
System.out.println("before reversing the arraylist elements"+list);
        Collections.reverse(list);
 System.out.println("after reversing the arraylist elements"+list);
    }
}
