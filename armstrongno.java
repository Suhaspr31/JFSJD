import java.util.Scanner;

public class armstrongno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 3 digit number: ");
        int n = sc.nextInt();
        int original = n;
        int d = 0;
        int sum = 0;
        while (n > 0) {
            d = n % 10;
            sum = sum + (d * d * d);
            n = n / 10;
        }
        if (original == sum) {
            System.out.println(original +" is an Armstrong number. ");
        } else {
            System.out.println(original + " is not Armstrong number. ");
        }
    }
}
