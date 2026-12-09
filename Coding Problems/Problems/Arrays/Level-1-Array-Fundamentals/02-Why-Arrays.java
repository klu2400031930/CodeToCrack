
public class WhyArrays {

    public static void main(String[] args) {

        // Creating an array to store marks of 5 students.
        int[] marks = {85, 90, 75, 88, 95};

        // Starting total from 0 before adding all marks.
        int total = 0;

        // Using a loop to access each student's marks.
        for (int i = 0; i < marks.length; i++) {

            // Adding the current student's marks to the total.
            total = total + marks[i];

        }

        // Displaying the total marks of all students.
        System.out.println("Total Marks: " + total);

    }
}

