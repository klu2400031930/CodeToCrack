# Topic 01: Introduction to Arrays

## 1. What is an Array?

An Array is a linear data structure used to store multiple values of the same data type under a single variable name.

**Simple Explanation:**

Suppose we want to store the marks of 5 students.

Without Arrays, we need to create 5 separate variables:

```java
int mark1 = 85;
int mark2 = 90;
int mark3 = 75;
int mark4 = 88;
int mark5 = 95;
```

Instead of creating multiple variables, we can use an Array:

```java
int[] marks = {85, 90, 75, 88, 95};
```

Now, all 5 marks are stored using a single variable name called `marks`.

## 2. Why do we use Arrays?

- To store multiple values using a single variable name.
- To reduce the need for creating multiple variables.
- To access elements easily using index numbers.
- To perform operations on multiple values efficiently.
- To organize and manage data easily.

## 3. How does an Array work?

An Array stores elements in indexed positions.

Example:

```java
int[] marks = {85, 90, 75, 88, 95};
```

| Index | Value |
|---|---:|
| 0 | 85 |
| 1 | 90 |
| 2 | 75 |
| 3 | 88 |
| 4 | 95 |

**Important:**

- Array indexing starts from `0`.
- The first element is stored at index `0`.
- The second element is stored at index `1`.
- The last element is stored at index `length - 1`.

## 4. Accessing Array Elements

We can access an individual element using its index.

**Syntax:**

```java
arrayName[index];
```

**Example:**

```java
int[] marks = {85, 90, 75, 88, 95};

System.out.println(marks[0]);
System.out.println(marks[2]);
```

**Output:**

```text
85
75
```

**Explanation:**

- `marks[0]` returns `85`.
- `marks[2]` returns `75`.

## 5. Java Program

```java
public class IntroductionToArrays {

    public static void main(String[] args) {

        int[] marks = {85, 90, 75, 88, 95};

        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

    }
}
```

**Output:**

```text
85
90
75
88
95
```

## 6. Dry Run

Consider the following array:

```java
int[] marks = {85, 90, 75, 88, 95};
```

| Statement | Output |
|---|---:|
| `marks[0]` | 85 |
| `marks[1]` | 90 |
| `marks[2]` | 75 |
| `marks[3]` | 88 |
| `marks[4]` | 95 |

## 7. Important Points

1. Array is a linear data structure.
2. An Array stores multiple elements using a single variable name.
3. Java arrays store elements of the same data type.
4. Array indexing starts from `0`.
5. Each element can be accessed using its index.
6. Java arrays have a fixed length after creation.
7. Accessing an invalid index results in `ArrayIndexOutOfBoundsException`.

## 8. Advantages of Arrays

- Easy to store multiple values.
- Easy to access elements using indexes.
- Useful for searching and sorting operations.
- Reduces the number of individual variables.

## 9. Disadvantages of Arrays

- Fixed size after creation.
- Stores elements of the same data type.
- Inserting and deleting elements can require shifting other elements.

## 10. Practice Questions

- [ ] What is an Array?
- [ ] Why do we use Arrays?
- [ ] What is an Array index?
- [ ] Why does Array indexing start from 0?
- [ ] How do you access the third element of an Array?
- [ ] What happens when we access an invalid index?
- [ ] Write a Java program to create an Array of 5 integers and print its elements.

## 11. Revision Checklist

- [ ] Understood the concept of Arrays.
- [ ] Understood Array indexing.
- [ ] Understood how to access elements.
- [ ] Executed the Java program independently.
- [ ] Completed the practice questions.
- [ ] Revised the topic.