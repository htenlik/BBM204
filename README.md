# BBM204 Software Laboratory II - Programming Assignments

This repository contains my programming assignments for **BBM204 Software Laboratory II** at Hacettepe University.

All assignments are implemented in **Java (OpenJDK 11)** and focus on algorithm design, data structures, graph algorithms, dynamic programming, greedy strategies, XML parsing, regular expressions, and empirical algorithm analysis.

---

## Repository Structure

```text
BBM204/
├── A1/
│   ├── src/
│   ├── TrafficFlowDataset.csv
│   └── result graphs
├── A2/
│   └── src/
├── A3/
│   └── src/
└── A4/
    └── src/
```

---

## Assignment 1 - Algorithm Complexity Analysis

The first assignment focuses on implementing and analyzing sorting algorithms. The main goal is to compare theoretical time complexities with empirical running time measurements on different input sizes and input orders.

Implemented sorting algorithms:

- Comb Sort
- Insertion Sort
- Shaker Sort
- Shell Sort
- Radix Sort

The algorithms are tested on a traffic flow dataset by sorting the **Flow Duration** column. Experiments are performed on random input data, already sorted input data, and reversely sorted input data. The results are measured in milliseconds and visualized using charts to compare the practical performance of the algorithms.

### Result Graphs

If the result images are included in the repository, GitHub will display them below:

![Random Input Results](A1/Random%20Input.png)

![Sorted Input Results](A1/Sorted%20Input.png)

![Reverse Sorted Input Results](A1/Reverse%20Sorted%20Input.png)

![Sample Test](A1/Sample%20Test.png)

### Key Concepts

- Time complexity analysis
- Auxiliary space complexity
- Sorting algorithms
- Empirical performance measurement
- Random, sorted, and reverse-sorted input behavior
- Java-based plotting with XChart

---

## Assignment 2 - Dynamic Programming and Greedy Algorithms

The second assignment consists of two algorithmic problems.

### Part 1 - Opening the Scrolls

This part uses **dynamic programming** to maximize the number of scrolls collected under a limited oxygen/time constraint. The program decides whether to generate knowledge or open a safe-lock at each minute.

### Part 2 - Gathering the Artifacts

This part uses a **greedy algorithm** to minimize the number of spaceships required to carry artifacts with different weights. Artifacts are placed into ships with a fixed capacity by prioritizing heavier artifacts first.

### Key Concepts

- Dynamic programming
- Greedy programming
- Optimization under constraints
- File input processing
- State transition logic
- Resource allocation

---

## Assignment 3 - Alien Flora Genome Analysis

The third assignment focuses on XML parsing and graph algorithms through an alien genome analysis scenario.

The program reads genome data from an XML file and builds genome clusters as graph structures. It then evaluates possible evolutions and adaptations between genomes.

Main tasks:

- Parse genome information from XML
- Build genome clusters using graph representation
- Identify connected genome groups
- Evaluate possible evolution pairs
- Evaluate possible adaptation pairs
- Use shortest path logic for adaptation cost calculation

### Key Concepts

- XML parsing in Java
- Graph representation
- Connected components
- Minimum evolution factor calculation
- Dijkstra's algorithm
- Weighted graph traversal

---

## Assignment 4 - Club Fair Setup Planner and Campus Navigator

The fourth assignment contains two graph-based applications.

### Part 1 - Club Fair Setup Planning

This part schedules booth setup tasks for a university club fair. Each task has a duration and dependencies. The program calculates the earliest possible start and end times for every task and finds the minimum project duration.

### Part 2 - Campus Navigator App

This part finds the fastest route between two campus locations. The user can walk between any two points or use golf cart lines between specific stations. The program combines walking and cart routes to calculate the fastest path.

### Key Concepts

- Topological ordering
- Task dependency scheduling
- Earliest start/end time calculation
- Project duration calculation
- Regular expressions
- Shortest path calculation
- Graph modeling
- Route reconstruction

---

## Technologies Used

- Java
- OpenJDK 11
- XML parsing
- Regular expressions
- File I/O
- Graph algorithms
- Dynamic programming
- Greedy algorithms
- XChart for plotting

---

## How to Run

Each assignment has its own `src` folder. Go into the corresponding source directory and compile the Java files.

### Assignment 1

Assignment 1 uses the traffic flow dataset and generates timing results/plots for different sorting algorithms.

```bash
cd A1/src
javac *.java -d .
java Main
```

### Assignment 2

```bash
cd A2/src
javac *.java -d .
java Main SafesDiscovered.dat ArtifactsFound.dat
```

### Assignment 3

```bash
cd A3/src
javac *.java -d .
java Main AlienFlora.xml
```

### Assignment 4

```bash
cd A4/src
javac *.java -d .
java Main projects.xml campus_navigator.dat
```

---

## Notes

- The assignments were developed individually as part of BBM204 Software Laboratory II.
- The main focus of this repository is algorithm implementation and analysis.
- Compiled files, IDE-specific files, and temporary build outputs are excluded from the repository.
