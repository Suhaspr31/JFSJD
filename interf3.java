interface parent1{
    void parentdemo(String color);
}
interface child1 extends parent1{
    void childdemo(float height);
}

class grandpa implements child1{
    public void parentdemo(String color){
        System.out.println("Color: "+color);
    }
    public void childdemo(float height){
        System.out.println("Height: "+height);
    }
}

public class interf3 {
    public static void main(String[] args) {
        grandpa ob = new grandpa();
        ob.parentdemo("Black Nigga");
        ob.childdemo(5.5f);

    }

}
