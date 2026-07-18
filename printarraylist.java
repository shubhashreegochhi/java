

// import java.util.ArrayList;

//     public class printarraylist{
    

// public static void main(String args[]){
//     ArrayList<Integer> list = new ArrayList<>();
//         list.add(16);
//         list.add(60);
//         list.add(20);
//         list.add(67);
//         list.add(18);
//         System.out.println(" the array elements are");
//   for(int i=0;i<list.size();i++){
// System.out.println(list.get(i));

//     }
// }
//     }



// enhanced for-each loop

import java.util.ArrayList;
public class printarraylist{
    public static void main(String[] args) {
   ArrayList<Integer> list = new ArrayList<>();
        list.add(16);
        list.add(60);
        list.add(20);
        list.add(67);
        list.add(18);
 System.out.println("  using for each loop the array elements are");
   for(int num:list){
    System.out.println(num);


   }
        };
}
