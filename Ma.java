import java.util.Scanner;

class mobile {
    public void mobiledetails(String name, String color, String RAM, String ROM) {
        System.out.println("Name: "+ name + "\nColor: "+ color+ "\nRAM: "+ RAM+ "\nROM: "+ROM);
    }
    public void battery(int b){
        if(b<30){
            System.out.println("Battery is low. Connect your charger.");
        }
        else if (b >= 30 && b < 90) {
                System.out.println("Battery is fine.");
            }
            else
            {
                System.out.println("Battery Message : Winner Winner Chicken Dinner.");
            }
        }
}
public class Ma{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        mobile ob = new mobile();
        System.out.println("Enter the mobile details: ");
        String n = sc.nextLine();
        String c = sc.nextLine();
        String ra = sc.nextLine();
        String ro = sc.nextLine();
        System.out.println("Enter the battery percentage:");
        int b = sc.nextInt();
        ob.mobiledetails(n,c,ra,ro);
        ob.battery(b);
    }
}

