


public class exampleoftrycatch{
    public static void main(String[] args) {
        try {
          int[] arr={10,20,30,40,50};
          System.out.println("element:"+arr[6]);
           System.out.println("element:"+arr[2]/0);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("error:"+e.getMessage());


            
         
        }
    } 
}