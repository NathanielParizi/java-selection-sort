# Selection Sort in Java

Find the smallest remaining value and swap it into the next position. Each pass extends the sorted prefix by one.

## Big O complexity

For n elements, the implementation uses O(n²) time even on sorted input and O(1) auxiliary space.

## Run

```sh
javac SelectionSort.java
java SelectionSort
```

Expected output

```text
[-2, 0, 4, 4, 5]
```
