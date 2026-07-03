class ClassImp extends Thread{
    public void run(){
        System.out.println("Inside Thread Class");
    }
}

class InterfaceImp implements Runnable{
    public void run(){
        System.out.println("Inside Runnable Interface");
    }
}


public class TestThread {
    public static void main(String[] args){
        ClassImp c= new ClassImp();
        c.start();
        InterfaceImp i= new InterfaceImp();
        Thread t= new Thread(i);
        t.start();
        try{
            c.join();
            t.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
