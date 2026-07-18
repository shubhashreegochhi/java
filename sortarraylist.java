
import java.util.ArrayList;
import java.util.Collections;
    public class sortarraylist {
    

public static void main(String args[]){
    ArrayList<Integer> list = new ArrayList<>();
        list.add(16);
        list.add(60);
        list.add(20);
        list.add(67);
        list.add(18);
System.out.println(" before sorting the array elements"+list);      
    Collections.sort(list);
System.out.println(" after sorting the array elements"+list);

    }
}

