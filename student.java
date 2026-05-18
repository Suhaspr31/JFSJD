class student {
    String Sname = "Suhas";
    String branch = "CSE";
    int rollno = 101;
    long Phno = 234234234;
}

class employee{
    String Ename = "Seb";
    int Salary = 10000;
    int Empid = 207;
}

class m{
public static void main(String[] args) {
    student ob = new student();
    System.out.println("Student Name: "+ ob.Sname+" Branch: "+ob.branch+" Roll number: "+ob.rollno+" Phone number: "+ob.Phno);
    employee obj = new employee();
    System.out.print("Employee Name: "+ obj.Ename+" Salary: "+obj.Salary+" EmployeeID : "+obj.Empid);
    }
}

