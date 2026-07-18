class MyThread1 extends Thread {
    public void run(){
        for(int i=0;i<5;i++){0u//***99660iii9uhhu */
            System.out.println("i am lazy thread");
        }
        System.out.println("I'm entered into sleeping stage");
        try{
            Thread.sleep(3000);
            System.out.println("Hello");
        }
        catch (InterruptedException e){
            System.out.println("i got interrupted");
        }
    }
}
class ThreadInterruptDemo1{
    public static void main(String[] args){
        MyThread1 t=new MyThread1();
        t.start();
        t.interrupt();
        System.out.println("end of main thread");
    }
}
    

