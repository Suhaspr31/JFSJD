class abc{
    public void add(int a, int b){
        System.out.println("Addition: "+(a+b));
    }
    public int sub(int a, int b){
        return a-b;
    }
    public int mul(int a, int b){
        return a*b;
    }
    public int div(int a, int b){
        return a/b;
    }
    public int mod(int a, int b){
        return a%b;
    }
}
public class method4 {
    public static void main(String[] args){
        abc ob = new abc();
        ob.add(5,4);
        System.out.println("Subtraction: "+ob.sub(8, 8));
        System.out.println("Multiplication: "+ob.mul(8,16));
        System.out.println("Remainder: "+ob.div(4,16));
        System.out.println("Quotient: "+ob.mod(4,16));
    }
}
