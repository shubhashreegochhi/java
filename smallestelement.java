public class smallestelement {
    public static void main(String[] args) {
       int[] number={12,45,67,90,34,23,8};
         int min=number[0];
         for(int i=1;i<7;i++){
            if(min>number[i]){
                min=number[i];
            }
         }
         System.out.print("maximum number"+" "+min); 
    }
}
