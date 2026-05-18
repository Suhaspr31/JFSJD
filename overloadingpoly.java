class abd{
    public void add(int a, int b){
        System.out.println(a+b);
    }
    public void add(int a, int b, int c){
        System.out.println(a+b+c);
    }
}
public class overloadingpoly {
    public static void main(String[] args) {
        abd ob = new abd();
        ob.add(2,8);
        ob.add(55,175,3654);
    }
}
