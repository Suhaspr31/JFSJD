class game {

    private String name="suhas";
    private int health=75;
    private int level=15;

    public String getName(){
        return name;
    }

    public int getHealth(){
        return health;
    }

    public int getLevel(){
        return level;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setHealth(int health){
        if (health<=20){
            System.out.println("You will die soon!!!");
        }
        else{
            this.health = health;
        }
    }

    public void setLevel(int level){
        this.level=level;
    }
}

public class encaps2 {
    public static void main(String[] args) {

        game ob = new game();
        System.out.println("Name: "+ob.getName()+"\nHealth: "+ob.getHealth()+"\nLevel: "+ob.getLevel());
        ob.setName("spr");
        ob.setHealth(29);
        ob.setLevel(4);
        System.out.println("Name: "+ob.getName()+"\nHealth: "+ob.getHealth()+"\nLevel: "+ob.getLevel());

    }
}