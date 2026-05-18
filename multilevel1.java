class demo1{
    public void grandpa(){
        System.out.println("Grandpa");
    }
}

class demo2 extends demo1{
    public void papa(){
        System.out.println("Papa");
    }
}

class demo3 extends demo2{
    public void child(){
        System.out.println("Child");
    }
}

public class multilevel1 {
    public static void main(String[] args) {
        demo3 ob2 = new demo3();
        ob2.child();
        ob2.papa();
        ob2.grandpa();
    }
}
