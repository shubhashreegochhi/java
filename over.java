 class addition{
    int add(int a){
         return a+a;
    }
    int add(int a,int b){
         return a+b;          
    }
       int add(int a,int b,int c){
         return a+b+c;          
    }
 }
 public class over {
    public static void main(String[] args) {
        addition a1=new addition();
          System.out.println( a1.add(4));
          System.out.println(a1.add(4,5));
          System.out.println(a1.add(4,5,7));
}
 }
