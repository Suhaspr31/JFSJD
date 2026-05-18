abstract class dheema{
    abstract void message(String a);
    void success(){
        System.out.println("data updated successfully.");
    }
}

class dhem extends dheema{
    void message(String a){
        System.out.println(a+" message sent.");
    }

}
public class abstract2 {
    public static void main(String[] args) {
        dhem ob = new dhem();
        ob.success();
        ob.message("SSSSS");
    }
}
