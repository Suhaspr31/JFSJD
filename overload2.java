class overloading{
    public void area(int a) {
        System.out.println("Area of square: "+(a*a));
    }
    public void area(int l, int b) {
        System.out.println("Area of rectangle: "+(l*b));
    }
    public void area(float r) {
        System.out.println("Area of Circle: "+(3.14*r*r));
    }
}


public class overload2 {
    public static void main(String[] args) {
        overloading ob = new overloading();
        ob.area(4);
        ob.area(4.5f);
        ob.area(2, 5);
    }
}
