public class removeelement {
    public static void main(String[] args) {
        int[] number={1,2,3,4,5,6,7};
        int key=3;
        for(int i=0;i<=6;i++){
            if(key==number[i]){
              number[i]=number[i+1];
              
            }
        }

        
          for (int i=0;i<7;i++){
            System.out.print(number[i]);
        }
}
}

