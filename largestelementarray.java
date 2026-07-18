public class largestelementarray{
    public static void main(String[] agrs){
        int[] arr={10,50,20,80,40};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("largest :"+ max );
    }
}