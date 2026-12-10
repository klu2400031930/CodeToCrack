
class ArrayDeclaration {

    public static void main(String[] args) {

        // Declaring Array variables.
        int[] numbers;
        String[] names;
        double[] prices;

        // Creating Arrays.
        numbers = new int[3];
        names = new String[2];
        prices = new double[3];

        // Assigning values to integer Array.
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        // Assigning values to String Array.
        names[0] = "Ravi";
        names[1] = "Kiran";

        // Assigning values to double Array.
        prices[0] = 10.5;
        prices[1] = 20.5;
        prices[2] = 30.5;

        // Printing integer Array elements.
        System.out.println("Numbers:");
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);

        // Printing String Array elements.
        System.out.println("Names:");
        System.out.println(names[0]);
        System.out.println(names[1]);

        // Printing double Array elements.
        System.out.println("Prices:");
        System.out.println(prices[0]);
        System.out.println(prices[1]);
        System.out.println(prices[2]);
    }
}

/*
Expected Output:

Numbers:
10
20
30
Names:
Ravi
Kiran
Prices:
10.5
20.5
30.5
*/
