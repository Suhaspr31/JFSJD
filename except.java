public class except {
    public static void main(String[] args){
        int a = 10;
        int b =0;
        try
        {
            System.out.println(a/b);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        int[] array={1,2,3,4,5};
        try
        {
            System.out.println(array[5]);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
        catch (Exception e){
            System.out.println("Modification not possible");
        }
        finally {
            System.out.println(a+b);
        }
    }
}

// throw and throws
/* public void checkage(int age){
throw exception
}

*/
/*public void add(int a, int b) throws{
statements
}
 */