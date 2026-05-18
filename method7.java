import java.util.Scanner;

class bank {
    int balance=0;
    public void deposit(int amount){
        balance = balance+amount;
        System.out.println("Amount deposited: "+ amount);
        System.out.println(" Total Balance is "+ balance);

    }
    public void withdraw(int amount){
        if(amount<=balance){
            balance = balance-amount;
            System.out.println("Amount withdrawn: "+ amount);
            System.out.println(" Total Balance is "+ balance);
        }
        else{
            System.out.println("Insufficient balance.");
        }
    }
}
public class method7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount to be deposited: ");
        int a = sc.nextInt();
        bank ob = new bank();
        ob.deposit(a);
        System.out.println("Enter the amount to be withdrawn:");
        int b = sc.nextInt();
        bank obj = new bank();
        obj.withdraw(b);
    }
}
