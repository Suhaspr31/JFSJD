class Bank{
    String ifsc;
    Bank(String ifsc){
        this.ifsc=ifsc;
    }
    public void B(){
        System.out.println("IFSC: "+ifsc);
    }
}

class person1 extends Bank{
    String name;
    String address;
    person1(String ifsc, String name, String address) {
        super(ifsc);
        this.name = name;
        this.address = address;
    }
    public void p1(){
        System.out.println("Name: "+name+"\nAddress: "+address);
    }
}

class person2 extends Bank{
    String name;
    String Account_no;
    person2(String ifsc, String name, String Account_no){
        super(ifsc);
        this.name=name;
        this.Account_no=Account_no;
    }
    public void p2(){
        System.out.println("Name: "+name+"\nAccount Number: "+Account_no);
    }
}

public class heirar {
    public static void main(String[] args) {
        person1 ob = new person1("123ABC", "SPR", "14th Street Nagavara");
        ob.B();
        ob.p1();
        person2 ob2 = new person2("123AVC", "SMD", "AV223423FG3344");
        ob2.B();
        ob2.p2();
    }
}
