import java.util.Scanner;

class car{
    int speed = 50;
    public void carspeed(int m){
        speed=speed+m;
        System.out.println("Speed of car is "+speed+" km/h");
    }
}
public class method3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Accelrator speed :");
        int m = sc.nextInt();
        car ob = new car();
        ob.carspeed(m);
    }
}
