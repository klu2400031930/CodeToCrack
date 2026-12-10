
class ArrayInitialization {
    public static void main(String[] args) {

        // Creating an array with 5 elements.
        int[] numbers = new int[5];

        // Initializing array elements using a loop.
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (i + 1) * 10;
        }

        // Printing array elements.
        System.out.println("Array Elements:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}

/*
Expected Output:

Array Elements:
10
20
30
40
50
*/
