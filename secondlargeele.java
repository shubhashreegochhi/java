    public calss secondlargeel{
        public static void main(String[] args){
            int[] arr={10,50,80,40,20};
            int largest=Integer.MIN_VALUE;
            int second=Interger.MIN_VALUE;
             for(int num:arr){
                if(num>largest){
                    second=largest;
                    largest=num;
                }
                else if(num>second && num!=largest){
                    second=num;
                }
             }
             System.out.println("second largest :" +second);
        }
    }