public class Prgm1
{
        public static void main(String[] args) {
            Electronic e=new Electronic("Laptop",100);

            System.out.printf("Electronic\n"+"===============\n"+"name : %s"+"\n"+"Price : %d"+"\ndiscounted price : "+"%.2f",e.name,e.price,(e.price*0.1));
            Gros g=new Gros("Apple",200);
            System.out.printf("\n\nGros\n"+"===============\n"+"name : %s"+"\n"+"Price : %d"+"\ndiscounted price : %.2f",g.name,g.price,(g.price*0.15));
            Fashion f=new Fashion("Shirt",150);
            System.out.printf("\n\nFashion\n"+"===============\n"+"name : %s"+"\n"+"Price : %d"+"\ndiscounted price : %.2f",f.name,f.price,(f.price*0.2));
        }
    }
    class product
    {
        String name;
        int price;
        product(String name,int price)
        {
            this.name=name;
            this.price=price;
        }

    }
    class Electronic extends product
    {
        Electronic(String name,int price)
        {
            super(name,price);
        }
    }
    class Gros extends product
    {
        Gros(String name,int price)
        {
            super(name,price);
        }
    }
    class Fashion extends product
    {
        Fashion(String name,int price)
        {
            super(name,price);
        }
    }