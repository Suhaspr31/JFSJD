import java.util.Scanner;

public class fibb {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter value of n: ");
            int n = sc.nextInt();
            int f1 = 0, f2 = 1;
            System.out.print("Fibonacci Series: ");
            for (int i = 1; i <= n; i++){
                System.out.print(f1 + " ");
                int f3 = f1 + f2;
                f1 = f2;
                f2 = f3;
            }
        }
}

