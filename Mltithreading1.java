class Zomato extends Thread {
    public void run(){
        for(int i = 0; i < 3; i++){
            System.out.println(Thread.currentThread().getName() + ": Order from Zomato.");
        }
    }
}

class Swiggy extends Thread {
    public void run(){
        for(int i = 0; i < 3; i++){
            System.out.println(Thread.currentThread().getName() + ": Order from Swiggy.");
        }
    }
}

public class Mltithreading1 {
    public static void main(String[] args) {
        Zomato ob1 = new Zomato();
        Swiggy ob2 = new Swiggy();

        ob1.setName("Zomato Thread");
        ob2.setName("Swiggy Thread");

        ob1.start();
        ob2.start();
    }
}