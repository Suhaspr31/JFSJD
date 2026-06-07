import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers:");
        int n = sc.nextInt();
        int m = sc.nextInt();

        //Rectangle for different n and m values
        // Square for same n and m values
        for(int i = 1; i<=n;i++){
            for(int j =1; j <=m; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        //Hollow rectangle
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (i == 1 || j == 1 || i == n || j == m) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
        //Rightangled triangle
        for(int i = 1 ;i <= n ;i++ ){
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        System.out.println();
        //Reverse Rightangled triangle
        for(int i = n; i >= 1; i--){
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        System.out.println();
        //Equilateral triangle
        for(int i = 1; i <= n; i++){
            for(int k = 1; k <= n-i; k++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        //Reverse Equilateral triangle
        for(int i = n; i >= 1; i--){
            for(int k = n; k > i; k--){
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        //Diamond
        for(int i = 1; i <= n; i++){
            for(int k = 1; k <= n-i; k++) {
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i = n-1; i >= 1; i--){
            for(int k = n; k > i; k--){
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        //Rightangled triangle inverted 180^degree
        for(int i = 1; i <= n ; i++){
            for(int k = 1; k <= n-i; k++){
                System.out.print("   ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        System.out.println();
        //Reversed rightangled triangle inverted 180^degree
        for(int i = n; i >= 1 ; i--){
            for(int k = 1; k <= n-i; k++){
                System.out.print("   ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
