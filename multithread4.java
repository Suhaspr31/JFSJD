class employee1 extends Thread{
    String id;
    String ename;
    String role;
    String cname;
    String dept;
    employee1(String id, String ename,String role,String cname,String dept){
        this.id=id;
        this.ename=ename;
        this.role=role;
        this.cname=cname;
        this.dept=dept;
    }
    public void run(){
        System.out.println("Employee ID: "+id);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Employee name: "+ename);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Role:"+role);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Company Name: "+cname);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Department: "+dept);
    }
}

class company extends  Thread{
    String cname;
    String branch;
    String address;
    company(String cname, String branch, String address){
        this.cname=cname;
        this.branch=branch;
        this.address=address;
    }
    public void run(){
        System.out.println("Company name: "+cname);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Branch: "+branch);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Address: "+address);
    }

}

public class multithread4 {
    public static void main(String[] args) {
        employee1 ob = new employee1("12ABSP23SP", "Seb", "Manager", "Tata","Sales");
        ob.start();
        company ob1= new company("Tata", "Bengaluru", "Veeranapalya,Bengaluru,Karnataka");
        ob1.start();
    }
}


