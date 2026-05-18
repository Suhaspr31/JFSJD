class Phone{
    int ram;
    int rom;
    public void md(int ram, int rom){
        this.ram=ram;
        this.rom=rom;
        System.out.println("Parent Class");
        System.out.println("RAM: "+ram+"GB"+"\nROM: "+rom+"GB");
    }
}

class vivo extends Phone{
    String name;
    int price;
    public void md(String name,int ram, int rom, int price){
        this.price=price;
        this.name=name;
        System.out.println("Child Class");
        System.out.println("Name: "+name+"\nRAM: "+ram+"GB"+"\nROM: "+rom+"GB"+"\nPrice: Rs."+price);
   }
}

class samsung extends Phone{
    String name;
    int battery;
    public void md(String name,int ram, int rom, int battery){
        this.battery=battery;
        this.name=name;
        System.out.println("Child Class");
        System.out.println("Name: "+name+"\nRAM: "+ram+"GB"+"\nROM: "+rom+"GB"+"\nBattery: "+battery+"%");
    }
}
public class methodoverride3 {
    public static void main(String[] args) {
        vivo ob = new vivo();
        ob.md("Vivo", 8, 128, 12000);
        samsung ob1 = new samsung();
        ob1.md("Samsung",8,128,88);
    }
}
