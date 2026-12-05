public class TypeCasting {

    public static void main(String[] args) {

        // Widening Casting
        int number = 25;
        double result = number;

        System.out.println("Widening: " + result);

        // Narrowing Casting
        double value = 15.75;
        int converted = (int) value;

        System.out.println("Narrowing: " + converted);
    }
}