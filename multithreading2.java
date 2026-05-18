class Zomato1 implements Runnable {
    public void run(){
        for(int i = 0; i < 3; i++){
            System.out.println(Thread.currentThread().getName() + ": Order from Zomato.");
        }
    }
}

class Swiggy1 implements Runnable {
    public void run(){
        for(int i = 0; i < 3; i++){
            System.out.println(Thread.currentThread().getName() + ": Order from Swiggy.");
        }
    }
}
public class multithreading2 {
    public static void main(String[] args) {
        Zomato1 ob1 = new Zomato1();
        Swiggy1 ob2 = new Swiggy1();

        Thread t1 = new Thread(ob1);
        Thread t2 = new Thread(ob2);

        t1.setName("Zomato Thread");
        t2.setName("Swiggy Thread");

        t1.start();
        try {
            Thread.sleep(3000);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        t2.start();
    }
}
