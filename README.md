# java-sorting-algorithms

Sorting text arrays step by step.

## merge-sort

Merge sort that also handles a null array.

| File | What it does |
|---|---|
| [`MergeSort.java`](merge-sort/MergeSort.java) | Interface for the sort |
| [`StringMergeSort.java`](merge-sort/StringMergeSort.java) | Merge sort for strings |
| [`Driver.java`](merge-sort/Driver.java) | Sorts an array and tests a null one |

## merge-sort-bounds-check

Merge sort that is safe with wrong indexes.

| File | What it does |
|---|---|
| [`MergeSort.java`](merge-sort-bounds-check/MergeSort.java) | Interface for the sort |
| [`MergeSortImpl.java`](merge-sort-bounds-check/MergeSortImpl.java) | Merge sort with input checks |
| [`Driver.java`](merge-sort-bounds-check/Driver.java) | Tests normal, null and out of bounds input |

## merge-sort-tested

Final version with more tests.

| File | What it does |
|---|---|
| [`MergeSort.java`](merge-sort-tested/MergeSort.java) | Interface for the sort |
| [`MSort.java`](merge-sort-tested/MSort.java) | Clean merge sort |
| [`MergeSortTest.java`](merge-sort-tested/MergeSortTest.java) | Tests normal, one-item and empty arrays |

## selection-sort

Selection sort.

| File | What it does |
|---|---|
| [`SelectionSort.java`](selection-sort/SelectionSort.java) | Interface for the sort |
| [`StringSelectionSort.java`](selection-sort/StringSelectionSort.java) | Selection sort for strings |

## How to run

Open a folder in the terminal, then:

```
javac *.java
java ClassName
```
