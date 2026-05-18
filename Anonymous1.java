abstract class Dev{
    abstract void dev();

}
public class Anonymous1 {
    public static void main(String[] args) {
        Dev ob = new Dev()
        {
            public void dev()
            {
                System.out.println("Anonymous class.");
            }
        };
        ob.dev();

    }
}
