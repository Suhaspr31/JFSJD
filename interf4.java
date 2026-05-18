interface parent11{
    void parentdemo(String color);
}

interface parent22{
    void childdemo(float height);
}

class grandpa1 implements parent11,parent22{
    public void parentdemo(String color){
        System.out.println("Color: "+color);
    }
    public void childdemo(float height){
        System.out.println("Height: "+height);
    }
}

public class interf4 {
    public static void main(String[] args) {
        grandpa ob = new grandpa();
        ob.parentdemo("Black Nigga");
        ob.childdemo(7.5f);

    }

}
