
import java.util.ArrayList;
import java.util.Collections;
public class MaxElementArrayList {
public static void main(String[] args) {
ArrayList<Integer> list = new ArrayList<>();
list.add(12);
list.add(45);
list.add(7);
list.add(89);
list.add(23);
int max = Collections.max(list);
System.out.println("Largest element: " + max);
}
}