interface C1{
    String name = "Suhas";
    void C1details(String cname,String add);
}

interface C2 extends C1{
    static void C2details(String ename, int sal,String role){
        System.out.println("Employee Name: "+ename);
        System.out.println("Salary: "+sal);
        System.out.println("Role: "+role);
    }
}

interface C3 extends C1{
    void C3details(String dep,String proj);
}

class comp implements C2,C3{
    public void C1details(String cname,String add){
        System.out.println("Company name: "+cname);
        System.out.println("Address: "+add);
    }

//    public void C2details(String ename, int sal,String role){
//        System.out.println("Employee Name: "+ename);
//        System.out.println("Salary: "+sal);
//        System.out.println("Role: "+role);
//    }

    public void C3details(String dep,String proj){
        System.out.println("Department: "+dep);
        System.out.println("Project: "+proj);
    }

}
public class interf5 {
    public static void main(String[] args) {
        comp ob = new comp();
        ob.C1details("Mindmatrix","Bengaluru");
        C2.C2details("SPR",12000,"Developer");
        ob.C3details("CS","Kafka");
    }
}
