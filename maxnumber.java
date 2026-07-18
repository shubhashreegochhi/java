public class maxnumber {
    public static void main(String[] args) {
         int[] number={12,45,67,90,34,23,8};
         int max=number[0];
         for(int i=1;i<7;i++){
            if(max<number[i]){
                max=number[i];
            }
         }
         System.out.print("maximum number"+" "+max);
    }
}
