# Topic 02: Why Arrays?

## 1. Why Do We Need Arrays?

Suppose we want to store the marks of 5 students.

Without Arrays, we need to create separate variables for each student.

```java
int mark1 = 85;
int mark2 = 90;
int mark3 = 75;
int mark4 = 88;
int mark5 = 95;
```

**Problems with this approach:**

- We need to create separate variables for every student.
- Managing a large number of variables becomes difficult.
- Performing operations on all values becomes complicated.
- Code becomes lengthy and repetitive.

To solve these problems, we use Arrays.

## 2. Solution Using Arrays

Instead of creating multiple variables, we can store all values in a single Array.

```java
int[] marks = {85, 90, 75, 88, 95};
```

Now, all 5 students' marks are stored using one variable name called `marks`.

## 3. Main Reasons to Use Arrays

### 3.1 Store Multiple Values

Arrays allow us to store multiple values using a single variable name.

**Example:**

```java
int[] numbers = {10, 20, 30, 40, 50};
```

Here, five integer values are stored in one Array.

### 3.2 Reduce Code Length

Without Arrays, we need separate variables to store multiple values.

Using Arrays, we can store many values with a single declaration.

**Example:**

```java
int[] marks = new int[100];
```

This creates an integer Array that can store 100 elements.

### 3.3 Easy Access to Elements

We can access any element directly using its index.

**Example:**

```java
int[] marks = {85, 90, 75, 88, 95};

System.out.println(marks[2]);
```

**Output:**

```text
75
```

Here, `marks[2]` accesses the third element because Array indexing starts from 0.

### 3.4 Easy Traversal Using Loops

We can use loops to access and process all Array elements.

**Example:**

```java
int[] numbers = {10, 20, 30, 40, 50};

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

**Output:**

```text
10
20
30
40
50
```

Instead of writing separate print statements, we use a single loop to print all elements.

### 3.5 Easy to Perform Operations

Arrays make it convenient to perform operations on multiple values.

Some common operations are:

- Finding the sum of elements.
- Finding the maximum and minimum elements.
- Searching for an element.
- Sorting elements.
- Reversing an Array.

## 4. Real-Life Examples of Arrays

| Real-Life Situation | Array Elements |
|---|---|
| Student Marks | 85, 90, 75, 88 |
| Employee Salaries | 25000, 30000, 40000 |
| Daily Temperatures | 32, 34, 30, 29 |
| Product Prices | 100, 250, 500 |
| Player Scores | 10, 25, 40, 15 |

## 5. Difference Between Individual Variables and Arrays

| Individual Variables | Arrays |
|---|---|
| Multiple variables are required to store multiple values. | A single Array can store multiple values. |
| Managing many variables is difficult. | Managing multiple values is easier. |
| Each value is accessed using its variable name. | Each value is accessed using its index. |
| Repetitive code may be required. | Loops can process all elements. |

## 6. Disadvantages of Arrays

### 6.1 Fixed Size

Once an Array is created, its length cannot be changed.

### 6.2 Same Data Type

A Java Array stores elements of the same declared data type.

For example, an `int[]` stores integer values.

### 6.3 Insertion and Deletion

Inserting or deleting elements in the middle of an Array may require shifting other elements.

## 7. Java Program Example

**Problem:** Store the marks of 5 students in an Array and calculate their total marks.

**Code:**

```java
public class WhyArrays {

    public static void main(String[] args) {

        // Storing marks of 5 students in one Array.
        int[] marks = {85, 90, 75, 88, 95};

        // Initializing total to 0 before calculating the sum.
        int total = 0;

        // Adding each student's marks to the total.
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        // Displaying the total marks.
        System.out.println("Total Marks: " + total);
    }
}
```

**Output:**

```text
Total Marks: 433
```

## 8. Dry Run

| Iteration | marks[i] | Calculation | Total |
|---|---:|---|---:|
| 1 | 85 | 0 + 85 | 85 |
| 2 | 90 | 85 + 90 | 175 |
| 3 | 75 | 175 + 75 | 250 |
| 4 | 88 | 250 + 88 | 338 |
| 5 | 95 | 338 + 95 | 433 |

**Final Total = 433**

## 9. Important Points

1. Arrays store multiple values using a single variable name.
2. Arrays reduce repetitive variable declarations.
3. Elements can be accessed directly using indexes.
4. Loops help us traverse and process Array elements.
5. Arrays are useful for searching, sorting and other operations.
6. Java Arrays have a fixed length.
7. Java Arrays store elements of the same declared data type.

## 10. Practice Questions

- [ ] Why do we need Arrays?
- [ ] What problems occur when we use individual variables to store many values?
- [ ] How do Arrays reduce code length?
- [ ] How can we access an Array element?
- [ ] Why are loops useful when working with Arrays?
- [ ] Mention five real-life applications of Arrays.
- [ ] Write a Java program to store 5 numbers in an Array and print them.
- [ ] Write a Java program to calculate the sum of 5 Array elements.

## 11. Revision Checklist

- [ ] Understood why Arrays are needed.
- [ ] Understood the advantages of Arrays.
- [ ] Understood the disadvantages of Arrays.
- [ ] Understood the difference between variables and Arrays.
- [ ] Practiced the Java program independently.
- [ ] Completed the practice questions.
- [ ] Revised the topic.