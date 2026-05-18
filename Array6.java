import java.util.Scanner;

public class Array6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size: ");
        int n = sc.nextInt();
        System.out.println("Enter the array elements: ");
        int[] num = new int[n];
        for(int i = 0; i <n; i++){
            num[i]=sc.nextInt();
        }
        int[] num1 = new int[n];
        for(int i = 0; i < n; i++){
            num1[i]=num[i];
        }
        for(int i=0;i<n;i++){
            System.out.println(num1[i]);
        }
    }
}
