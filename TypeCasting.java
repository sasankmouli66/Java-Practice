public class TypeCasting
{
    public static void main(String[] args)
    {
        // int num = (byte)(98.2f);
        // System.out.println(num);

        int a = 20;
        byte b = (byte) a; // explicit cast from int to byte
        System.out.println(b);

        double d = 98.2;
        int num = (int) d; // explicit cast from double to int
        System.out.println(num);

        int num1 = 'c'; // implicit conversion from char to int
        System.out.println(num1);

        // Strings cannot be directly cast to primitive numeric types.
        // String name = "mouli";
        // byte Name = (byte) name; // invalid
        // System.out.println(Name);



    }
}