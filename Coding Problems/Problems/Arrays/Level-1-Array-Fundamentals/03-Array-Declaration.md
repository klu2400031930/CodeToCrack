# Topic 03: Array Declaration (Java)

## 1. What is Array Declaration?

Array Declaration ante Java lo oka Array variable ni declare cheyyadam.

Simple ga cheppalante, manam Array lo values store cheyyali anukunte, first Array variable ni declare cheyyali.

**Example:**

```java
int[] marks;
```

Ikkada `marks` ane Array variable ni declare chesam.

**Important:** Ee statement tho Array variable declare ayyindhi. Kaani actual Array object inka create avvaledhu.

## 2. Array Declaration Syntax

Java lo Array declare cheyyadaniki two common syntaxes unnayi.

**Method 1:**

```java
dataType[] arrayName;
```

**Method 2:**

```java
dataType arrayName[];
```

Rendu valid Java syntaxes.

Nenu first method (`dataType[] arrayName`) recommend chesthanu. Endhukante adhi Array type ni clear ga represent chesthundhi.

## 3. Understanding Each Part

```java
int[] marks;
```

| Part | Meaning |
|---|---|
| `int` | Array lo store cheyyaboye data type |
| `[]` | Idhi Array variable ani indicate chesthundhi |
| `marks` | Array variable name |
| `;` | Statement ending |

**More Examples:**

```java
String[] names;
double[] prices;
float[] salaries;
char[] grades;
boolean[] results;
```

Prathi Array lo declared data type ki suitable values store cheyyali.

## 4. Array Declaration vs Array Creation

Ee rendu concepts chala important. Confuse avvakudadhu.

**Array Declaration:**

```java
int[] numbers;
```

Ikkada Array variable declare chesam. Actual Array object create cheyyaledhu.

**Array Creation:**

```java
numbers = new int[5];
```

Ikkada `new` keyword use chesi 5 elements store cheyyagalige Array object create chesam.

**Both Together:**

```java
int[] numbers = new int[5];
```

Ikkada declaration and creation rendu oke statement lo jarigayi.

## 5. Array Declaration and Initialization Difference

Ee three statements madhya difference observe cheyyi.

```java
// Declaration
int[] numbers;

// Creation
numbers = new int[5];

// Initialization
numbers[0] = 10;
numbers[1] = 20;
```

- **Declaration:** Array variable declare cheyyadam.
- **Creation:** Memory lo actual Array object create cheyyadam.
- **Initialization:** Array elements ki values assign cheyyadam.

## 6. Different Data Types tho Array Declaration

Java lo different data types tho Arrays declare cheyochu.

```java
int[] numbers;
float[] prices;
double[] salaries;
char[] grades;
boolean[] results;
String[] names;
```

Array data type batti, aa Array lo store cheyyagalige values decide avuthayi.

## 7. Visual Representation

Ee code consider cheyyi:

```java
int[] numbers = new int[5];
```

Java lo `new int[5]` create chesinappudu, 5 integer elements ki space allocate avuthundhi.

**Array Representation:**

| Index | Default Value |
|---:|---:|
| 0 | 0 |
| 1 | 0 |
| 2 | 0 |
| 3 | 0 |
| 4 | 0 |

New ga create chesina `int` Array elements default ga `0` tho initialize avuthayi.

## 8. Important Rules of Array Declaration

1. Array variable ki valid Java identifier name undali.
2. `[]` use chesi Array type declare cheyyali.
3. Array data type decide chesaka, aa Array lo compatible values matrame store cheyyali.
4. Array variable declare cheyyadam and Array object create cheyyadam different.
5. Java lo `int[] numbers` and `int numbers[]` rendu valid.
6. Array variable ni declare chesina ventane actual Array object create avvadu.

## 9. Common Mistakes

### Mistake 1: Normal Variable vs Array Variable

**Incorrect for Array Declaration:**

```java
int numbers;
```

Idhi normal integer variable declaration. Array declaration kaadhu.

**Correct:**

```java
int[] numbers;
```

### Mistake 2: Creating an Array Without Using `new`

```java
int[] numbers;
numbers[0] = 10;
```

Ikkada actual Array object create cheyyakunda element access chesthunnam. Runtime lo `NullPointerException` vasthundhi.

**Correct:**

```java
int[] numbers = new int[5];
numbers[0] = 10;
```

## 10. Java Program: Array Declaration

### Problem Statement

Different data types tho Array variables declare chesi, vatini print cheyyali.

### Complete Java Code

```java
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

        // Assigning values.
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        names[0] = "Ravi";
        names[1] = "Kiran";

        prices[0] = 10.5;
        prices[1] = 20.5;
        prices[2] = 30.5;

        // Printing Array elements.
        System.out.println("Numbers: " + numbers[0] + ", " + numbers[1] + ", " + numbers[2]);

        System.out.println("Names: " + names[0] + ", " + names[1]);

        System.out.println("Prices: " + prices[0] + ", " + prices[1] + ", " + prices[2]);
    }
}
```

### Expected Output

```text
Numbers: 10, 20, 30
Names: Ravi, Kiran
Prices: 10.5, 20.5, 30.5
```

## 11. Line-by-Line Code Explanation

### 11.1 Class Declaration

```java
class ArrayDeclaration {
```

- `class` ante Java lo class create cheyyadaniki use chestham.
- `ArrayDeclaration` anedhi mana class name.
- `{` ante class body ikkada start avuthundhi.

### 11.2 Main Method

```java
public static void main(String[] args) {
```

Idhi Java program execution start ayye main method.

| Keyword | Meaning |
|---|---|
| `public` | JVM ee method ni access cheyyagaladhu. |
| `static` | Object create cheyyakunda method ni execute cheyochu. |
| `void` | Ee method emi return cheyyadhu. |
| `main` | Program execution start ayye method name. |
| `String[] args` | Command-line arguments receive cheyyadaniki. |

### 11.3 Array Declaration

```java
int[] numbers;
String[] names;
double[] prices;
```

- `numbers` – Integer Array variable.
- `names` – String Array variable.
- `prices` – Double Array variable.

Ikkada actual Arrays create cheyyaledhu.

### 11.4 Array Creation

```java
numbers = new int[3];
names = new String[2];
prices = new double[3];
```

- `new int[3]` – 3 integer elements ki space allocate chesthundhi.
- `new String[2]` – 2 String references ki space allocate chesthundhi.
- `new double[3]` – 3 double elements ki space allocate chesthundhi.

### 11.5 Assigning Values

```java
numbers[0] = 10;
numbers[1] = 20;
numbers[2] = 30;
```

`numbers` Array lo index 0 ki 10, index 1 ki 20, index 2 ki 30 assign chesthunnam.

Same way lo names and prices Arrays ki kuda values assign chesthunnam.

### 11.6 Printing Values

```java
System.out.println(numbers[0]);
```

`numbers[0]` ante index 0 lo unna value. `System.out.println()` use chesi aa value ni print chestham.

## 12. Complete Dry Run

Mana `numbers` Array ni consider cheddham.

**Initially:**

```java
int[] numbers = new int[3];
```

| Index | Default Value |
|---:|---:|
| 0 | 0 |
| 1 | 0 |
| 2 | 0 |

**Values Assign Chesaka:**

```java
numbers[0] = 10;
numbers[1] = 20;
numbers[2] = 30;
```

| Index | Updated Value |
|---:|---:|
| 0 | 10 |
| 1 | 20 |
| 2 | 30 |

Final ga Array lo `10, 20, 30` values untayi.

## 13. Important Concepts Used

1. **Array Declaration:** Array variable declare cheyyadaniki.
2. **Array Creation:** `new` keyword use chesi Array object create cheyyadaniki.
3. **Data Types:** Array lo store ayye values type decide cheyyadaniki.
4. **Array Indexing:** Elements ni access cheyyadaniki.
5. **Element Assignment:** Array elements ki values assign cheyyadaniki.
6. **Print Statement:** Values display cheyyadaniki.

## 14. Time and Space Complexity

Ee program lo fixed number of assignments and print operations unnayi.

- **Time Complexity:** O(1) – Fixed number of operations.
- **Space Complexity:** O(1) – Fixed-size Arrays create chesthunnam.

General ga `n` elements unna Array create chesthe, Array storage space O(n).

## 15. Common Interview Questions

1. What is Array Declaration?
2. What is the syntax for declaring an Array in Java?
3. What are the two ways to declare an Array?
4. What is the difference between Array Declaration and Array Creation?
5. What is the use of the `new` keyword?
6. Can we declare an Array without creating it?
7. What happens if we access an Array before creating it?
8. What is the difference between `int[] a` and `int a[]`?

## 16. Revision Checklist

### Theory

- [ ] Array Declaration meaning understood.
- [ ] Both declaration syntaxes learned.
- [ ] Different data types declaration practiced.
- [ ] Declaration and Creation difference understood.
- [ ] Initialization difference understood.
- [ ] `new` keyword purpose understood.
- [ ] Common mistakes understood.

### Programming

- [ ] Java program executed.
- [ ] Array creation and assignment practiced.
- [ ] Dry Run completed.
- [ ] Time and Space Complexity understood.
- [ ] Topic revised.
