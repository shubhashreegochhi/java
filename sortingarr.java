import java.util.Arrays;

public class sortingarr{
    public static void main(String[] args) {
        int[] arr={23,1,90,78,40};
        System.out.println("original array");
        for(int num:arr){
            System.out.println("numbers:"+num+" ");
        }
        Arrays.sort(arr);
System.out.println("sorted array:");
for(int num:arr){
    System.out.println(num+" ");
}


}
}
