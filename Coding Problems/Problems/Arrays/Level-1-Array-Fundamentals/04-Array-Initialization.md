# Topic 04: Array Initialization (Java)

## 1. What is Array Initialization?

Array Initialization ante Array elements ki values assign cheyyadam.

**Example:**

```java
int[] numbers = new int[5];

numbers[0] = 10;
numbers[1] = 20;
numbers[2] = 30;
numbers[3] = 40;
numbers[4] = 50;
```

Ikkada Array create chesaka, prathi index ki values assign chesthunnam. Idhe Array Initialization.

## 2. Different Methods of Array Initialization

Java lo manam different ways lo Arrays initialize cheyochu.

### Method 1: Direct Initialization (Using Array Initializer)

```java
int[] numbers = {10, 20, 30, 40, 50};
```

Ikkada manam direct ga Array values ichesam.

| Part | Meaning |
|---|---|
| `int[]` | Integer Array |
| `numbers` | Array variable name |
| `{}` | Array elements ni specify cheyyadaniki |
| `10, 20, 30, 40, 50` | Array values |

**Ikkada `new` keyword endhuku rayaledhu?**

Manam `new` keyword explicitly rayakapoyina, Java internally Array object create chesthundhi.

Conceptually, ee statement:

```java
int[] numbers = {10, 20, 30, 40, 50};
```

Ila equivalent explicit array creation syntax tho represent cheyochu:

```java
int[] numbers = new int[]{10, 20, 30, 40, 50};
```

Ante rendu cases lo actual Array object create avuthundhi.

- Method 1 lo manam `{}` use chesi values direct ga istham.
- Java Array object creation ni handle chesthundhi.
- Array size automatically values count batti decide avuthundhi.
- Ikkada 5 values unnayi kabatti Array length 5.

**Array Representation:**

| Index | Value |
|---:|---:|
| 0 | 10 |
| 1 | 20 |
| 2 | 30 |
| 3 | 40 |
| 4 | 50 |

### Method 2: Using `new` Keyword

```java
int[] numbers = new int[5];
```

Ee method lo manam explicit ga `new` keyword use chestham.

**`new` endhuku use chestham?**

Java lo Array anedhi oka object. Actual Array object create cheyyadaniki `new` keyword use chestham.

Ee statement lo:

| Part | Meaning |
|---|---|
| `int[]` | Integer Array type |
| `numbers` | Array variable name |
| `new` | Kotha Array object create cheyyadaniki |
| `int` | Integer elements store cheyyadaniki |
| `[5]` | Total 5 elements ki space allocate cheyyadaniki |

**Step-by-Step Execution:**

**Step 1:**

```java
int[] numbers;
```

Ikkada `numbers` ane Array reference variable declare chesam. Actual Array object inka create avvaledhu.

**Step 2:**

```java
numbers = new int[5];
```

Ikkada `new` keyword use chesi 5 integer elements store cheyyagalige Array object create chesam.

**Step 3:**

Java automatic ga default values assign chesthundhi.

| Index | Default Value |
|---:|---:|
| 0 | 0 |
| 1 | 0 |
| 2 | 0 |
| 3 | 0 |
| 4 | 0 |

**Step 4: Values Assign Cheyyadam**

```java
numbers[0] = 10;
numbers[1] = 20;
numbers[2] = 30;
numbers[3] = 40;
numbers[4] = 50;
```

Ippudu Array ila untundhi:

| Index | Value |
|---:|---:|
| 0 | 10 |
| 1 | 20 |
| 2 | 30 |
| 3 | 40 |
| 4 | 50 |

**Method 2 lo main points:**

- `new` keyword actual Array object create chesthundhi.
- `[5]` total elements count ni specify chesthundhi.
- Java default values assign chesthundhi.
- Tarvatha manam values assign cheyochu.

### Method 1 vs Method 2 – Main Difference

| Method 1 | Method 2 |
|---|---|
| `int[] a = {10, 20, 30};` | `int[] a = new int[3];` |
| Values direct ga istham. | First Array size istham. |
| `new` explicitly rayamu. | `new` explicitly rastam. |
| Size values count batti decide avuthundhi. | Size manam specify chestham. |
| Values already initialize ayyi untayi. | Elements default values tho start avuthayi. |

**Important:** Rendu methods lo kuda actual Array object create avuthundhi. Method 1 lo `new` keyword syntax lo explicitly rayalsina avasaram ledhu.

### Method 3: Declaration First, Initialization Later

```java
int[] numbers;

numbers = new int[]{10, 20, 30, 40, 50};
```

Ikkada first Array variable declare chesam.

Tarvatha `new` keyword use chesi Array create chesi values initialize chesam.

**Important:** Already declare chesina Array ki later direct ga `{}` initializer use cheyyalem.

**Incorrect:**

```java
int[] numbers;

numbers = {10, 20, 30};
```

**Correct:**

```java
int[] numbers;

numbers = new int[]{10, 20, 30};
```

### Method 4: Using a Loop

Large number of elements ki values assign cheyyali ante loop use cheyochu.

```java
int[] numbers = new int[5];

for (int i = 0; i < numbers.length; i++) {
    numbers[i] = (i + 1) * 10;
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

Ikkada loop automatic ga Array elements ki values assign chesthundhi.

## 3. Initialization of Different Data Types

Different data types ki suitable values initialize cheyochu.

```java
int[] numbers = {10, 20, 30};

double[] prices = {10.5, 20.5, 30.5};

char[] grades = {'A', 'B', 'C'};

String[] names = {"Ravi", "Kiran", "Rahul"};

boolean[] results = {true, false, true};
```

## 4. Default Values of Array Elements

Manam `new` keyword use chesi Array create chesi values assign cheyyakapothe, Java automatic ga default values initialize chesthundhi.

| Data Type | Default Value |
|---|---|
| `int` | 0 |
| `float` | 0.0f |
| `double` | 0.0 |
| `char` | `'\u0000'` |
| `boolean` | false |
| Reference types (e.g. String) | null |

**Example:**

```java
int[] numbers = new int[3];

System.out.println(numbers[0]);
System.out.println(numbers[1]);
System.out.println(numbers[2]);
```

**Output:**

```text
0
0
0
```

**Note:** Ee default values Array elements ki apply avuthayi. Local variables ki automatic ga default values assign avvavu.

## 5. Difference Between Declaration, Creation and Initialization

Ee three concepts chala important. Confuse avvakudadhu.

```java
// Declaration
int[] numbers;

// Creation
numbers = new int[5];

// Initialization
numbers[0] = 10;
numbers[1] = 20;
```

| Concept | Example | Meaning |
|---|---|---|
| Declaration | `int[] numbers;` | Array reference variable declare cheyyadam |
| Creation | `new int[5]` | Actual Array object create cheyyadam |
| Initialization | `numbers[0] = 10;` | Element ki value assign cheyyadam |

**Combined example:**

```java
int[] numbers = new int[5];
```

Ikkada declaration and creation oke statement lo jaruguthayi.

## 6. Important Rules

1. Array direct initialization lo `{}` use chestham.
2. `new` keyword tho Array create chesi size specify cheyochu.
3. Array create chesetappudu size decide avuthundhi.
4. Java default values automatically assign chesthundhi.
5. Array indexing 0 nunchi start avuthundhi.
6. Valid indexes `0` nunchi `length - 1` varaku untayi.
7. Array size kanna ekkuva index access chesthe `ArrayIndexOutOfBoundsException` vasthundhi.
8. Already declared Array ki later initialize cheyyalante `new int[]{...}` syntax use cheyyali.

## 7. Common Mistakes

### Mistake 1: Incorrect Initialization After Declaration

```java
int[] numbers;

numbers = {10, 20, 30};
```

Ila separate ga declare chesina Array ki direct `{}` initializer assign cheyyalem.

**Correct:**

```java
int[] numbers;

numbers = new int[]{10, 20, 30};
```

### Mistake 2: Accessing an Invalid Index

```java
int[] numbers = new int[3];

numbers[3] = 40;
```

Array size 3 kabatti valid indexes 0, 1, 2 matrame. Index 3 access chesthe `ArrayIndexOutOfBoundsException` vasthundhi.

**Correct:**

```java
numbers[2] = 40;
```

## 8. Java Program: Array Initialization

### Problem Statement

5 integers tho Array create chesi, loop use chesi values initialize chesi, anni elements print cheyyali.

### Complete Java Code

```java
class ArrayInitialization {

    public static void main(String[] args) {

        // Creating an Array with 5 elements.
        int[] numbers = new int[5];

        // Initializing Array elements using a loop.
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (i + 1) * 10;
        }

        // Printing Array elements.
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
```

## 9. Line-by-Line Explanation

### 9.1 Array Creation

```java
int[] numbers = new int[5];
```

5 elements store cheyyagalige integer Array create chesam.

### 9.2 For Loop

```java
for (int i = 0; i < numbers.length; i++)
```

- `int i = 0` – Index 0 nunchi start.
- `i < numbers.length` – Array length varaku loop execute.
- `i++` – Prathi iteration tarvatha index 1 increase.

### 9.3 Initialization

```java
numbers[i] = (i + 1) * 10;
```

Ikkada current index ki value calculate chesi assign chesthunnam.

| i | Calculation | Assigned Value |
|---:|---|---:|
| 0 | (0 + 1) × 10 | 10 |
| 1 | (1 + 1) × 10 | 20 |
| 2 | (2 + 1) × 10 | 30 |
| 3 | (3 + 1) × 10 | 40 |
| 4 | (4 + 1) × 10 | 50 |

### 9.4 Printing

Second loop use chesi Array lo unna values anni print chesthunnam.

## 10. Complete Dry Run

Initially:

```java
int[] numbers = new int[5];
```

| Index | Initial Value |
|---:|---:|
| 0 | 0 |
| 1 | 0 |
| 2 | 0 |
| 3 | 0 |
| 4 | 0 |

Loop execute ayyaka:

| Iteration | Index | Calculation | Updated Value |
|---:|---:|---|---:|
| 1 | 0 | (0 + 1) × 10 | 10 |
| 2 | 1 | (1 + 1) × 10 | 20 |
| 3 | 2 | (2 + 1) × 10 | 30 |
| 4 | 3 | (3 + 1) × 10 | 40 |
| 5 | 4 | (4 + 1) × 10 | 50 |

**Final Array:**

```text
[10, 20, 30, 40, 50]
```

## 11. Time and Space Complexity

- **Time Complexity:** O(n) – Initialization loop and printing loop each n times execute avuthayi.
- **Space Complexity:** O(n) – n elements store cheyyadaniki Array create chesthunnam.

## 12. Common Interview Questions

1. What is Array Initialization?
2. What are the different ways to initialize an Array in Java?
3. Why do we use the `new` keyword?
4. Is `new` required when using direct Array initialization?
5. What is the difference between `new int[5]` and `{10,20,30}`?
6. Can we initialize an Array after declaration?
7. What are the default values of Array elements?
8. Can we initialize an Array using a loop?
9. What happens if we access an invalid Array index?
10. What is the difference between Declaration, Creation and Initialization?

## 13. Revision Checklist

### Theory

- [ ] Array Initialization meaning understood.
- [ ] Direct Initialization understood.
- [ ] Method 1 lo `new` endhuku explicitly rayamo understood.
- [ ] Method 2 lo `new` purpose understood.
- [ ] Method 1 and Method 2 difference understood.
- [ ] Initialization after declaration understood.
- [ ] Loop-based initialization understood.
- [ ] Default values learned.
- [ ] Declaration, Creation and Initialization difference understood.
- [ ] Common mistakes understood.

### Programming

- [ ] Different initialization methods practiced.
- [ ] Java program understood and executed.
- [ ] Dry Run completed.
- [ ] Time and Space Complexity understood.
- [ ] Interview questions revised.
