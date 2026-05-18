import java.util.Scanner;

public class array4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter the array elements: ");
        int[] num = new int[n];
        for(int i = 0; i <n; i++){
            num[i]=sc.nextInt();
        }
        int even =0; int odd=0;
        for(int i=0; i<n;i++){
            if(num[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Even: "+even);
        System.out.println("Odd: "+odd);
    }
}
