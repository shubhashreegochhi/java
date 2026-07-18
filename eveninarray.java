public class eveninarray {
    public static void main(String[] args) {
        int[]  number={7,3,67,88,54,99,79,53,12,62};
        System.out.println("even elements in array:");
        for (int i = 0; i < 10; i++) {
            if(number[i]%2==0){
                System.out.print(number[i]+" ");
            }
        }
    }
}
