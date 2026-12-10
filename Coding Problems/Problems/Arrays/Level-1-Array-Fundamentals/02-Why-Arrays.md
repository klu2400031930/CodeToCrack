# Topic 02: Why Arrays?

## 1. Why Do We Need Arrays?

Suppose manam 5 students marks store cheyyali anukundham.

Arrays use cheyyakunda prathi student ki separate variable create cheyyali.

**Example:**

```java
int mark1 = 85;
int mark2 = 90;
int mark3 = 75;
int mark4 = 88;
int mark5 = 95;
```

Ila prathi student ki separate variable create cheyyadam badhulu, Array use cheyochu.

### Problems with Individual Variables

- Prathi value ki separate variable create cheyyali.
- Ekkuva variables unte manage cheyyadam difficult avuthundhi.
- Anni values meedha operations perform cheyyadam complicated avuthundhi.
- Code lengthy ga and repetitive ga maruthundhi.

Ee problems solve cheyyadaniki manam Arrays use chestham.

## 2. Solution Using Arrays

Separate variables create cheyyakunda, anni values ni oke Array lo store cheyochu.

**Example:**

```java
int[] marks = {85, 90, 75, 88, 95};
```

Ippudu 5 students marks anni `marks` ane oke variable name tho store chesam.

Ante 5 separate variables create cheyyalsina avasaram lekunda, oke Array lo anni values store chesam.

## 3. Main Reasons to Use Arrays

### 3.1 Store Multiple Values

Arrays use chesi multiple values ni oke variable name tho store cheyochu.

**Example:**

```java
int[] numbers = {10, 20, 30, 40, 50};
```

Ikkada 5 integer values ni `numbers` ane oke Array lo store chesam.

### 3.2 Reduce Code Length

100 students marks store cheyyali anuko.

100 separate variables create cheyyadam badhulu, Array use cheyochu.

**Example:**

```java
int[] marks = new int[100];
```

Ee statement 100 integer elements store cheyyagalige Array create chesthundhi.

### 3.3 Easy Access to Elements

Array lo manaki kavalsina element ni dhaani index use chesi direct ga access cheyochu.

**Example:**

```java
int[] marks = {85, 90, 75, 88, 95};

System.out.println(marks[2]);
```

**Output:**

```text
75
```

Ikkada `marks[2]` ante index 2 lo unna value. Adhi 75.

Array indexing 0 nunchi start avuthundhi kabatti index 2 ante third element.

### 3.4 Easy Traversal Using Loops

Array lo unna elements anni access cheyyadaniki loops use cheyochu.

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

Ikkada 5 elements ni print cheyyadaniki 5 separate print statements rayalsina avasaram ledhu.

Oka `for loop` use chesi anni elements print chesam.

### 3.5 Easy to Perform Operations

Arrays use chesi multiple values meedha different operations perform cheyochu.

Common operations:

- Sum of elements.
- Maximum and minimum element.
- Searching an element.
- Sorting elements.
- Reversing an Array.

Ee operations anni manam future topics lo practice chestham.

## 4. Real-Life Examples of Arrays

| Real-Life Situation | Array Elements |
|---|---|
| Student Marks | 85, 90, 75, 88 |
| Employee Salaries | 25000, 30000, 40000 |
| Daily Temperatures | 32, 34, 30, 29 |
| Product Prices | 100, 250, 500 |
| Player Scores | 10, 25, 40, 15 |

Real life lo okate category ki chendina multiple values store cheyyalsina situations chala untayi. Alanti situations lo Arrays useful ga untayi.

## 5. Difference Between Individual Variables and Arrays

| Individual Variables | Arrays |
|---|---|
| Multiple values kosam multiple variables create cheyyali. | Oke Array lo multiple values store cheyochu. |
| Ekkuva variables manage cheyyadam difficult. | Multiple values manage cheyyadam easy. |
| Variable name use chesi value access chestham. | Index use chesi value access chestham. |
| Repetitive code rayalsi ravachu. | Loops use chesi elements process cheyochu. |

## 6. Disadvantages of Arrays

Arrays useful ayinappatiki konni limitations kuda unnayi.

### 6.1 Fixed Size

Array create chesaka dhaani length ni change cheyyalem.

Example:

```java
int[] numbers = new int[5];
```

Ikkada 5 elements store cheyyagalige Array create chesam. Normal Java Array length ni tarvatha increase or decrease cheyyalem.

### 6.2 Same Data Type

Java Array lo same declared data type ki chendina values store cheyyali.

Example:

```java
int[] numbers = {10, 20, 30, 40};
```

Ikkada integer values matrame store chesthunnam.

### 6.3 Insertion and Deletion

Array middle lo oka element insert or delete cheyyalante migatha elements ni shift cheyyalsi ravachu.

---

# 7. Java Program: Calculate Sum of Array Elements

### Problem Statement

5 students marks ni oka Array lo store chesi, aa 5 students total marks calculate cheyyali.

**Given Array:**

```java
int[] marks = {85, 90, 75, 88, 95};
```

Ee 5 values ni add chesi total calculate cheyyali.

**Expected Output:**

```text
Total Marks: 433
```

## 8. Complete Java Code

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

## 9. Line-by-Line Code Explanation

### 9.1 Class Declaration

```java
public class WhyArrays {
```

- `public` ante ee class ni vere places nunchi kuda access cheyochu.
- `class` ante Java lo class create cheyyadaniki use chestham.
- `WhyArrays` anedhi mana class name.
- `{` ante class body ikkada start avuthundhi.

Simple ga cheppalante, mana Java program ni `WhyArrays` ane class lopala rasthunnam.

### 9.2 Main Method

```java
public static void main(String[] args) {
```

Idhi Java program execution start ayye main method.

Ee syntax lo prathi keyword ki oka meaning untundhi.

| Keyword | Meaning |
|---|---|
| public | JVM ee method ni access cheyyagaladhu. |
| static | Object create cheyyakunda method ni execute cheyochu. |
| void | Ee method emi return cheyyadhu. |
| main | Program execution start ayye method name. |
| String[] args | Command-line arguments receive cheyyadaniki. |

**Important:** Java program execution start avvadaniki `main` method entry point ga work avuthundhi.

### 9.3 Array Creation

```java
int[] marks = {85, 90, 75, 88, 95};
```

Ee line lo 5 students marks ni `marks` ane Array lo store chesthunnam.

Prathi part meaning chuddam:

- `int` – Array lo integer values store chestham.
- `[]` – Idhi Array ani indicate chesthundhi.
- `marks` – Mana Array name.
- `=` – Right side lo unna values ni left side variable ki assign chesthundhi.
- `{85, 90, 75, 88, 95}` – Array lo store ayye values.

**Array Representation:**

| Index | Value |
|---|---:|
| 0 | 85 |
| 1 | 90 |
| 2 | 75 |
| 3 | 88 |
| 4 | 95 |

Ikkada total 5 elements unnayi. Indexing 0 nunchi start avuthundhi.

### 9.4 Total Variable

```java
int total = 0;
```

Ikkada `total` ane integer variable create chesi starting value `0` assign chesam.

**Endhuku 0 assign chesam?**

Manam 5 students marks add chesi total calculate cheyyali.

Starting lo total daggara emi undadhu kabatti 0 tho start chestham.

Example:

- Starting total = 0
- First mark add chesthe total = 85
- Second mark add chesthe total = 175

Ila prathi sari total value update avuthu untundhi.

### 9.5 For Loop

```java
for (int i = 0; i < marks.length; i++) {
```

Ikkada manam `for loop` use chesthunnam.

**Endhuku loop use chesthunnam?**

Mana Array lo 5 elements unnayi. Prathi element ni separate ga access chesi add cheyyakunda, loop use chesi anni elements ni automatic ga process cheyochu.

For loop lo 3 important parts untayi.

#### A. Initialization

```java
int i = 0;
```

- `i` ane variable create chesthunnam.
- Starting value `0` assign chesthunnam.
- Array index 0 nunchi start avuthundhi kabatti `i = 0` use chesthunnam.

#### B. Condition

```java
i < marks.length
```

- `marks.length` ante Array lo total elements count.
- Mana Array lo 5 elements unnayi kabatti `marks.length = 5`.
- `i` value 5 kanna thakkuva unnantha varaku loop execute avuthundhi.
- `i = 5` ayinappudu condition false avuthundhi. Appudu loop stop avuthundhi.

#### C. Update

```java
i++
```

- Prathi iteration complete ayyaka `i` value 1 increase avuthundhi.
- Example: 0 → 1 → 2 → 3 → 4 → 5.

### For Loop Execution

| Iteration | i Value | Condition | Result |
|---|---:|---|---|
| 1 | 0 | 0 < 5 | True |
| 2 | 1 | 1 < 5 | True |
| 3 | 2 | 2 < 5 | True |
| 4 | 3 | 3 < 5 | True |
| 5 | 4 | 4 < 5 | True |
| 6 | 5 | 5 < 5 | False |

Condition false ayyaka loop execution stop avuthundhi.

### 9.6 Sum Calculation

```java
total = total + marks[i];
```

Idhi mana program lo most important line.

Dheenini simple ga break cheddham:

- `total` – Already calculate ayina sum.
- `marks[i]` – Current index lo unna mark.
- `total + marks[i]` – Previous total ki current mark add chesthunnam.
- `=` – New result ni malli `total` variable lo store chesthunnam.

**First Iteration:**

```java
total = 0 + 85;
```

Ippudu `total = 85`.

**Second Iteration:**

```java
total = 85 + 90;
```

Ippudu `total = 175`.

Ila prathi iteration lo total update avuthundhi.

### 9.7 Printing the Result

```java
System.out.println("Total Marks: " + total);
```

Ikkada `System.out.println()` use chesi output print chesthunnam.

- `"Total Marks: "` – Ee text screen meedha print avuthundhi.
- `+` – Text ki total value ni join chesthundhi.
- `total` – Final ga calculate ayina sum.

Final output:

```text
Total Marks: 433
```

---

# 10. Complete Dry Run

**Initial Array:**

```java
int[] marks = {85, 90, 75, 88, 95};
```

**Initial Total:**

```java
int total = 0;
```

Ippudu loop ela execute avuthundho step-by-step chuddam.

| Iteration | i | marks[i] | Calculation | Updated Total |
|---|---:|---:|---|---:|
| 1 | 0 | 85 | 0 + 85 | 85 |
| 2 | 1 | 90 | 85 + 90 | 175 |
| 3 | 2 | 75 | 175 + 75 | 250 |
| 4 | 3 | 88 | 250 + 88 | 338 |
| 5 | 4 | 95 | 338 + 95 | 433 |

**Final Total = 433**

### Dry Run Explanation

1. First iteration lo `i = 0`. `marks[0]` value 85. Total 0 + 85 = 85.
2. Second iteration lo `i = 1`. `marks[1]` value 90. Total 85 + 90 = 175.
3. Third iteration lo `i = 2`. `marks[2]` value 75. Total 175 + 75 = 250.
4. Fourth iteration lo `i = 3`. `marks[3]` value 88. Total 250 + 88 = 338.
5. Fifth iteration lo `i = 4`. `marks[4]` value 95. Total 338 + 95 = 433.

Next `i = 5` avuthundhi. Condition `5 < 5` false kabatti loop stop avuthundhi.

Final ga `total = 433` print avuthundhi.

---

# 11. Important Concepts Used in This Program

Ee single program lo manam ee concepts use chesam:

1. **Class:** Java program ni organize cheyyadaniki.
2. **Main Method:** Program execution start avvadaniki.
3. **Array:** Multiple marks store cheyyadaniki.
4. **Variable:** Total marks store cheyyadaniki.
5. **For Loop:** Array elements anni access cheyyadaniki.
6. **Array Length:** Total elements count telusukovadaniki.
7. **Addition:** Marks anni add cheyyadaniki.
8. **Print Statement:** Final result display cheyyadaniki.

# 12. Time and Space Complexity

### Time Complexity: O(n)

Array lo unna prathi element ni loop okkasari visit chesthundhi.

Mana example lo 5 elements unnayi kabatti 5 iterations execute avuthayi.

Array lo `n` elements unte, loop `n` times execute avuthundhi.

Anduke Time Complexity **O(n)**.

### Space Complexity: O(1)

Ee program lo `total` and `i` lanti extra variables matrame use chesthunnam.

Array size perigina kuda ee extra variables count peragadhu.

Anduke auxiliary Space Complexity **O(1)**.

---

# 13. Practice Questions

### Conceptual Questions

- [ ] Why do we need Arrays?
- [ ] What problems occur when we use individual variables to store many values?
- [ ] How do Arrays reduce code length?
- [ ] How can we access an Array element?
- [ ] Why are loops useful when working with Arrays?
- [ ] Mention five real-life applications of Arrays.
- [ ] What are the disadvantages of Arrays?
- [ ] What is the difference between Individual Variables and Arrays?

### Coding Questions

- [ ] 5 integers tho oka Array create chesi anni elements print cheyyi.
- [ ] 5 students marks store chesi total calculate cheyyi.
- [ ] 3 students marks store chesi total calculate cheyyi.
- [ ] 10 integers unna Array sum calculate cheyyi.
- [ ] `marks` Array lo values change chesi total calculate cheyyi.
- [ ] `total = total + marks[i]` statement ni own words lo explain cheyyi.
- [ ] For loop lo `i < marks.length` endhuku use chesthamo explain cheyyi.
- [ ] `i++` remove chesthe em jaruguthundho explain cheyyi.

---

# 14. Revision Checklist

### Theory

- [ ] Why Arrays are needed ardham chesukunnanu.
- [ ] Arrays valla advantages ardham chesukunnanu.
- [ ] Arrays disadvantages ardham chesukunnanu.
- [ ] Individual Variables and Arrays difference nerchukunnanu.
- [ ] Real-life applications understand chesukunnanu.

### Programming

- [ ] Array creation ardham chesukunnanu.
- [ ] Total variable purpose ardham chesukunnanu.
- [ ] For loop lo three parts ardham chesukunnanu.
- [ ] `marks.length` purpose ardham chesukunnanu.
- [ ] `total = total + marks[i]` logic ardham chesukunnanu.
- [ ] Complete Dry Run chesanu.
- [ ] Program ni independently write and execute chesanu.
- [ ] Time and Space Complexity ardham chesukunnanu.
- [ ] Practice questions complete chesanu.
- [ ] Topic revise chesanu.