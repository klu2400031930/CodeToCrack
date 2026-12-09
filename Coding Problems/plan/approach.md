# How to Approach a Coding Problem (6-Step Framework)

Oka coding problem ni chusinappudu ventane code rayadam start cheyakunda, ee **6-step mental framework** follow avvandi:

## 1. Problem ni Clear ga Ardam Chesukondi (2 mins)
Question ni 2 sarlu chadavandi. Ee 3 questions meeku meere vesukondi:
* **Input enti?** (Array aa, String aa, Integer aa?)
* **Output enti?** (Boolean aa, Index aa, Count aa?)
* **Edge cases emaina unnaya?** (Array empty ga unte? Negative numbers unte? Duplicates unte?)

## 2. Constraints Chudandi (Secret Clue!)
Question kinda unna **Constraints** (e.g., `1 <= N <= 10^5`) meeku ye algorithm vadalo hint istayi:
* **$N \le 10^3$:** $O(N^2)$ (nested loops) work avuthundi.
* **$N \le 10^5$:** $O(N)$ leda $O(N \log N)$ kavali (`HashMap`, `Two Pointers`, `Sorting`). Nested loops vesthe **TLE (Time Limit Exceeded)** vasthundi.

## 3. Pen & Paper tho Manual ga Solve Cheyandi (3 mins)
Code gurinchi asalu alochinchakunda, ichina example ni mee brain tho manual ga solve cheyandi.
* *Example:* `[2, 7, 11, 15]`, target `9` icharu. Mee brain ventane `2 + 7 = 9` ani ela gurthu pattindi? Aa thought process ni step-by-step paper meeda rayandi.

## 4. Brute Force (First Working Idea)
Mundu slow aina parvaledu, **work ayye simple logic** alochinchandi.
* "Prathi element ni migatha anni elements tho compare chestha" (2 `for` loops).
* Interviews lo kuda direct optimal solution cheppakunda, mundu Brute Force chepthe interviewer ki mee thinking clear ga ardam avuthundi.

## 5. Optimize Cheyandi (Pattern Matching)
Brute force lo ekkada time waste avuthundo chudandi:
* *"Nenu prathi sari array lo search chesthunna"* $\rightarrow$ **`HashSet` / `HashMap`** vadithe $O(1)$ lo aipothundi.
* *"Array sorted ga undi, pairs kavali"* $\rightarrow$ **`Two Pointers`** vadandi.
* *"Subarray / Substring continuous ga kavali"* $\rightarrow$ **`Sliding Window`** vadandi.
* *"Top K elements / Smallest-Largest kavali"* $\rightarrow$ **`PriorityQueue` (Heap)** vadandi.

## 6. Code & Dry Run
Logic fix ayyaka Java code rayandi. Submit chese mundu:
* Oka chinna test case teeskoni line-by-line values ela change avuthunnayo check cheyandi.
* Empty input (`[]`) or single element (`[5]`) ki code crash avvakunda chusukondi.

---

### Golden Rule
Oka problem meeda **25–30 minutes** try chesaka kuda logic raakapothe, **Solution/Editorial chudandi**. Logic ardam chesukoni, screen close chesi, malli **sonthanga code rayandi**. Appude mee brain lo aa pattern register avuthundi.