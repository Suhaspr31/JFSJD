class University{
    String name;
    University(String name){
        this.name=name;
    }
    public void Un(){
        System.out.println("University Name: "+name);
    }
}

class College1 extends University{
    String address;
    String clgname;
    College1(String name,String clgname, String address){
        super(name);
        this.address=address;
        this.clgname=clgname;
    }
    public void Clg(){
        System.out.println("College Name: "+clgname+"\nAddress: "+address);
    }
}

class College2 extends University{
    int noofdept;
    String clgname;
    College2(String name,String clgname, int noofdept){
        super(name);
        this.noofdept=noofdept;
        this.clgname=clgname;
    }
    public void Clg2(){
        System.out.println("College Name: "+clgname+"\nNumber of Department: "+noofdept);
    }
}

class College3 extends University{
    int noofstd;
    String clgname;
    College3(String name, String clgname, int noofstd){
        super(name);
        this.noofstd=noofstd;
        this.clgname=clgname;
    }
    public void Clg3(){
        System.out.println("College Name: "+clgname+"\nNumber of Students: "+noofstd);
    }
}

public class heirar1 {
    public static void main(String[] args) {
        College1 ob1=new College1("VTU", "SVCE", "Bangalore");
        ob1.Un();
        ob1.Clg();
        College2 ob2=new College2("VTU", "SVIT", 6);
        ob2.Un();
        ob2.Clg2();
        College3 ob3 = new College3("VTU","MVIT", 160);
        ob3.Un();
        ob3.Clg3();
    }
}
