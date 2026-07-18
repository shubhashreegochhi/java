public class coll {
    public static void main(String[] args) {
        
    //   int[] number=new int[5];
    //    number[0]=1;
    //    number[1]=2;
    //    number[2]=3;
    //     number[3]=4;
    //     number[4]=5;
    //     number[5]=6;
        int[] number={1,2,3,4,5,6};
        int key=4;
        for(int i=0;i<5;i++){
           if(key==number[i]){
            System.out.print(i);
          } 
          // else{
          //   System.out.print("donot found");
          // }
        }
}
}