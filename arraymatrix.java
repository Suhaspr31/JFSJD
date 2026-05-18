import java.util.Scanner;

public class arraymatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        int[][] arr1 = new int[n][n];
        System.out.println("Enter the matrix elements: ");
        for(int i = 0; i < n; i++){
            for(int j =0; j< n; j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Matrix Elements are : ");
        for(int i =0; i < n; i++){
            for(int j =0; j<n; j++){
                System.out.print(arr1[i][j]+" ");
            }
            System.out.println();
        }

    }
}
