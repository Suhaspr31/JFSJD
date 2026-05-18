abstract class bank1{
    String id;
    int amount;
    bank1(String id, int amount){
        this.id=id;
        this.amount=amount;

    }
    public abstract void display();
    void success(){
        System.out.println(id+" "+amount);
    }

}

class store extends bank1{
    String sname;

    store(String id, int amount, String sname){
        super(id, amount);
        this.sname=sname;
    }
    public void display(){
        System.out.println("Transaction ID: "+id+"\nAmount: "+amount+"\nStore name: "+sname);
    }
}

class refund extends bank1{
    String reason;

    refund(String id, int amount, String reason) {
        super(id,amount);
        this.reason=reason;
    }

    public void display(){
        System.out.println("Transaction ID: "+id+"\nAmount: "+amount+"\nReason: "+reason);
    }

}
public class abstract3 {
    public static void main(String[] args) {
        store ob = new store("1234ABD2345",10000,"Sigma");
        ob.display();
        ob.success();
        refund ob1 = new refund("434DC342DD",100,"IDK");
        ob1.display();
        ob1.success();
    }
}
