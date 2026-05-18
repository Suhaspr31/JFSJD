import java.util.Scanner;

public class array3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] num = new int[n];
        System.out.println("Enter the array elements");
        for(int i = 0; i <n; i++){
            num[i] = sc.nextInt();
        }
        int max = num[0];
        for(int i = 0; i < n; i++ ){
        if(num[i]>max){
            max= num[i];
        }
    }
        System.out.println("MAX number: "+max);

    }
}
