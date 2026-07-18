public class secondlargest {
    public static void main(String[] args) {
        int arr[]={10,20,40,30};
        int max=arr[0];
        int sec_max=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                sec_max=max;
                max=arr[i];
           
            }
             System.out.println(sec_max);
            
        }
    }
}
