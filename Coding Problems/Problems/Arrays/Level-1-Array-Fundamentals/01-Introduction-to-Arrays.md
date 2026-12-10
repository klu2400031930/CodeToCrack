# Topic 01: Introduction to Arrays

## 1. What is an Array?

### Definition

Array anedhi oka **Linear Data Structure**. Dheenilo same data type ki chendina fixed number of elements ni oke variable name tho store chestham. Prathi element ni dhaani index use chesi access cheyochu.

### Simple Explanation

Array ante multiple boxes unna oka container laga anuko.

Prathi box lo oka value untundhi. Prathi box ki oka index number untundhi. Aa index number use chesi manaki kavalsina value ni access cheyochu.

**Example:**

Manaki 5 students marks store cheyyali anuko.

Arrays use cheyyakunda ila 5 separate variables create cheyyali:

```java
int mark1 = 85;
int mark2 = 90;
int mark3 = 75;
int mark4 = 88;
int mark5 = 95;
```

Ila prathi student ki separate variable create cheyyadam badhulu, Array use cheyochu.

```java
int[] marks = {85, 90, 75, 88, 95};
```

Ippudu 5 students marks anni `marks` ane oke variable name tho store chesesam.

### Important Characteristics of Arrays

1. **Linear Data Structure:** Array lo elements oka sequence lo arrange ayi untayi.
2. **Fixed Size:** Array create chesaka dhaani size ni change cheyyalem.
3. **Same Data Type:** Oka Java Array lo same declared data type ki chendina values matrame store cheyyagalamu.
4. **Single Variable Name:** Multiple values ni oke variable name tho store cheyochu.
5. **Index-Based Access:** Prathi element ni dhaani index number use chesi access cheyochu.
6. **Zero-Based Indexing:** Array indexing eppudu `0` nunchi start avuthundhi.
7. **Java Object:** Java lo Array anedhi oka Object.

## 2. Why Do We Use Arrays?

Arrays endhuku use chestham ante, multiple values ni easy ga store cheyyadaniki and manage cheyyadaniki.

Main reasons:

- Multiple values ni oke variable name tho store cheyochu.
- Prathi value ki separate variable create cheyyalsina avasaram undadhu.
- Index numbers use chesi elements ni easy ga access cheyochu.
- Loops use chesi anni elements ni process cheyochu.
- Searching and Sorting lanti operations cheyochu.
- Data ni easy ga organize and manage cheyochu.

## 3. How Does an Array Work?

Array lo prathi element ki oka index number untundhi. Aa index numbers use chesi elements ni access chestham.

**Example:**

```java
int[] marks = {85, 90, 75, 88, 95};
```

Ee Array lo values ela untayo chuddam:

| Index | Value |
|---|---:|
| 0 | 85 |
| 1 | 90 |
| 2 | 75 |
| 3 | 88 |
| 4 | 95 |

### Important Points

- Array indexing `0` nunchi start avuthundhi.
- First element index `0` lo untundhi.
- Second element index `1` lo untundhi.
- Third element index `2` lo untundhi.
- Last element index `length - 1` lo untundhi.

**Remember:** Array length 5 ayithe, indexes `0, 1, 2, 3, 4` untayi.

## 4. Accessing Array Elements

Array lo manaki kavalsina value ni access cheyyalante dhaani index number use cheyyali.

### Syntax

```java
arrayName[index];
```

### Example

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

### Explanation

- `marks[0]` ante index 0 lo unna value. Adhi `85`.
- `marks[2]` ante index 2 lo unna value. Adhi `75`.

Ila index number use chesi Array lo manaki kavalsina particular element ni access cheyochu.

## 5. Java Program

**Problem:** 5 students marks ni Array lo store chesi, anni marks print cheyyali.

### Code

```java
public class IntroductionToArrays {

    public static void main(String[] args) {

        // Creating an array to store marks of 5 students.
        int[] marks = {85, 90, 75, 88, 95};

        // Accessing and printing array elements using their indexes.
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // Finding the total number of elements in the array.
        System.out.println("Array Length: " + marks.length);

    }
}
```

### Output

```text
85
90
75
88
95
Array Length: 5
```

## 6. Dry Run

Ee Array ni teesukundham:

```java
int[] marks = {85, 90, 75, 88, 95};
```

Ippudu prathi index ni access chesthe em output vasthundho chuddam.

| Statement | Output |
|---|---:|
| `marks[0]` | 85 |
| `marks[1]` | 90 |
| `marks[2]` | 75 |
| `marks[3]` | 88 |
| `marks[4]` | 95 |
| `marks.length` | 5 |

### Dry Run Explanation

- `marks[0]` execute chesthe 85 print avuthundhi.
- `marks[1]` execute chesthe 90 print avuthundhi.
- `marks[2]` execute chesthe 75 print avuthundhi.
- `marks[3]` execute chesthe 88 print avuthundhi.
- `marks[4]` execute chesthe 95 print avuthundhi.
- `marks.length` execute chesthe Array lo total enni elements unnayo telusthundhi. Ikkada 5 elements unnayi kabatti 5 vasthundhi.

## 7. Advantages of Arrays

- Multiple values ni oke variable name tho store cheyochu.
- Index use chesi elements ni direct ga access cheyochu.
- Searching and Sorting operations cheyyadaniki useful.
- Separate variables create cheyyalsina avasaram thagguthundhi.
- Loops use chesi multiple elements ni easy ga process cheyochu.

## 8. Disadvantages of Arrays

- **Fixed Size:** Array create chesaka dhaani size ni change cheyyalem.
- **Same Data Type:** Oka Array lo same declared data type values matrame store cheyyali.
- **Insertion:** Middle lo element insert cheyyalante migatha elements ni shift cheyyalsi ravachu.
- **Deletion:** Element delete chesetappudu kuda migatha elements ni shift cheyyalsi ravachu.

## 9. Important Points to Remember

1. Array anedhi oka Linear Data Structure.
2. Multiple values ni oke variable name tho store cheyochu.
3. Java Arrays lo same declared data type elements store avuthayi.
4. Array indexing `0` nunchi start avuthundhi.
5. Index use chesi individual elements ni access cheyochu.
6. Java Arrays fixed length kaligi untayi.
7. Java lo Array anedhi oka Object.
8. Invalid index access chesthe `ArrayIndexOutOfBoundsException` vasthundhi.
9. Array length ni `arrayName.length` use chesi telusukovachu.

## 10. Practice Questions

### Conceptual Questions

- [x] Array ante enti?
- [ ] Arrays endhuku use chestham?
- [ ] Linear Data Structure ante enti?
- [ ] Arrays yokka main characteristics enti?
- [ ] Array Index ante enti?
- [ ] Array indexing endhuku 0 nunchi start avuthundhi?
- [ ] Array Length ki Array Index ki difference enti?
- [ ] Arrays valla advantages enti?
- [ ] Arrays yokka disadvantages enti?
- [ ] Invalid index access chesthe em error vasthundhi?

### Coding Questions

- [ ] 5 integers tho oka Array create chesi anni elements print cheyyi.
- [ ] 5 students marks store chesi third student marks print cheyyi.
- [ ] Array lo first and last elements print cheyyi.
- [ ] `length` property use chesi total elements count print cheyyi.

## 11. Revision Checklist

- [ ] Array definition ardham chesukunnanu.
- [ ] Array characteristics nerchukunnanu.
- [ ] Arrays endhuku use chesthamo ardham chesukunnanu.
- [ ] Array ela work avuthundho nerchukunnanu.
- [ ] Array indexing ardham chesukunnanu.
- [ ] Array elements ni access cheyyadam nerchukunnanu.
- [ ] Advantages and Disadvantages ardham chesukunnanu.
- [ ] Java program independently execute chesanu.
- [ ] Practice questions complete chesanu.
- [ ] Topic revise chesanu.