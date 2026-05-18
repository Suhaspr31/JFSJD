import java.util.Scanner;

public class sumofno{

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the value: ");
            int n = sc.nextInt();
            int sum=0;
            int i=0;
            do {
                sum=sum+i;
                i++;
            }while(i<=n);
            System.out.println("Sum of 1 to "+ n +" is: "+sum);
        }
}

