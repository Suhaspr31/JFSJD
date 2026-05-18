class dem{
    public void dema(){
        System.out.print("Hello ");
    }
}

class dem1 extends dem{
    public void dem1a(){
        System.out.print("World ");
    }
}

class dem2 extends dem{
    public void dem2a(){
        System.out.print("Coder");
    }
}

public class heirarchial {
    public static void main(String[] args) {
        dem1 ob = new dem1();
        dem2 ob1 = new dem2();

        ob.dema();
        ob.dem1a();

        ob1.dema();
        ob1.dem2a();
    }
}