# Linked List Sorting Assignment Explanation
**Source: [Arizono](https://github.com/zonzunzhe/Algodat.git)**

---

## 1. Overview

This project sorts a singly linked list of integers using six different sorting algorithms: Bubble Sort, Selection Sort, Insertion Sort, Merge Sort, Quick Sort, and Shell Sort. All six algorithms are called from a single `Main.java` file using the same original data. Each algorithm receives a fresh copy of the list so the results are independent and comparable.

### Project Structure

| File | Role |
| --- | --- |
| `Main.java` | Defines the `Node` and `Daftar` helper classes, and the `main` method that runs all six sorts |
| `BubbleSort.java` | Sorts the linked list using the Bubble Sort algorithm |
| `SelectionSort.java` | Sorts the linked list using the Selection Sort algorithm |
| `InsertionSort.java` | Sorts the linked list using the Insertion Sort algorithm |
| `MergeSort.java` | Sorts the linked list using the Merge Sort algorithm |
| `QuickSort.java` | Sorts the linked list using the Quick Sort algorithm |
| `ShellSort.java` | Sorts the linked list using the Shell Sort algorithm |
| `README.md` | This explanation report |

### How to Run

```bash
javac *.java
java Main
```

### Data Structure Illustration

```text
head
 |
 v
+----+------+    +----+------+    +----+------+    +----+------+
| 64 | next | -> | 25 | next | -> | 12 | next | -> | .. | next | -> ... -> null
+----+------+    +----+------+    +----+------+    +----+------+
```

---

## 2. Main.java

### Main.java, lines 1-9: Node class

```java
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
```

- `Node` is the building block of the singly linked list.
- Each node holds an integer value `data` and a reference `next` that points to the next node.
- The constructor sets `next` to `null`, meaning a new node is not yet connected to anything.

### Main.java, lines 11-43: Daftar helper class

```java
class Daftar {
    static Node tambah(Node head, int data) {
        Node nodeBaru = new Node(data);
        if (head == null) {
            return nodeBaru;
        }
        Node sementara = head;
        while (sementara.next != null) {
            sementara = sementara.next;
        }
        sementara.next = nodeBaru;
        return head;
    }

    static Node salin(Node head) {
        Node hasilKopi = null;
        Node sementara = head;
        while (sementara != null) {
            hasilKopi = tambah(hasilKopi, sementara.data);
            sementara = sementara.next;
        }
        return hasilKopi;
    }

    static void cetak(Node head) {
        Node sementara = head;
        while (sementara != null) {
            System.out.print(sementara.data + " -> ");
            sementara = sementara.next;
        }
        System.out.println("null");
    }
}
```

- `tambah` appends a new node with the given value at the end of the list and returns the head.
- `salin` creates a completely new copy of the list node by node, so sorting one copy does not affect the original.
- `cetak` prints the list in the format `64 -> 25 -> ... -> null` by walking every node.

### Main.java, lines 45-129: main method

```java
public class Main {
    public static void main(String[] args) {
        Node rantai = null;
        rantai = Daftar.tambah(rantai, 64);
        rantai = Daftar.tambah(rantai, 25);
        rantai = Daftar.tambah(rantai, 12);
        rantai = Daftar.tambah(rantai, 22);
        rantai = Daftar.tambah(rantai, 11);
        rantai = Daftar.tambah(rantai, 90);
        rantai = Daftar.tambah(rantai, 25);
        rantai = Daftar.tambah(rantai, 7);
        rantai = Daftar.tambah(rantai, 58);
        rantai = Daftar.tambah(rantai, 33);

        System.out.println("Data Awal:");
        Daftar.cetak(rantai);
        System.out.println();

        System.out.println("=============================");
        System.out.println("Bubble Sort");
        System.out.println("=============================");
        Node salinBubble = Daftar.salin(rantai);
        System.out.print("Sebelum : ");
        Daftar.cetak(salinBubble);
        salinBubble = BubbleSort.urutkan(salinBubble);
        System.out.print("Sesudah : ");
        Daftar.cetak(salinBubble);
        System.out.println();

        System.out.println("=============================");
        System.out.println("Selection Sort");
        System.out.println("=============================");
        Node salinSelection = Daftar.salin(rantai);
        System.out.print("Sebelum : ");
        Daftar.cetak(salinSelection);
        salinSelection = SelectionSort.urutkan(salinSelection);
        System.out.print("Sesudah : ");
        Daftar.cetak(salinSelection);
        System.out.println();

        System.out.println("=============================");
        System.out.println("Insertion Sort");
        System.out.println("=============================");
        Node salinInsertion = Daftar.salin(rantai);
        System.out.print("Sebelum : ");
        Daftar.cetak(salinInsertion);
        salinInsertion = InsertionSort.urutkan(salinInsertion);
        System.out.print("Sesudah : ");
        Daftar.cetak(salinInsertion);
        System.out.println();

        System.out.println("=============================");
        System.out.println("Merge Sort");
        System.out.println("=============================");
        Node salinMerge = Daftar.salin(rantai);
        System.out.print("Sebelum : ");
        Daftar.cetak(salinMerge);
        salinMerge = MergeSort.urutkan(salinMerge);
        System.out.print("Sesudah : ");
        Daftar.cetak(salinMerge);
        System.out.println();

        System.out.println("=============================");
        System.out.println("Quick Sort");
        System.out.println("=============================");
        Node salinQuick = Daftar.salin(rantai);
        System.out.print("Sebelum : ");
        Daftar.cetak(salinQuick);
        salinQuick = QuickSort.urutkan(salinQuick);
        System.out.print("Sesudah : ");
        Daftar.cetak(salinQuick);
        System.out.println();

        System.out.println("=============================");
        System.out.println("Shell Sort");
        System.out.println("=============================");
        Node salinShell = Daftar.salin(rantai);
        System.out.print("Sebelum : ");
        Daftar.cetak(salinShell);
        salinShell = ShellSort.urutkan(salinShell);
        System.out.print("Sesudah : ");
        Daftar.cetak(salinShell);
        System.out.println();
    }
}
```

- One linked list `rantai` is built by appending the ten values in order.
- The original list is printed once at the top.
- For each of the six sorting algorithms, `Daftar.salin` creates a fresh copy so every sort starts with the same unsorted data.
- Each section prints a visual separator, then the list before and after sorting.

---

## 3. BubbleSort.java

Bubble Sort repeatedly compares adjacent nodes. If a node's value is greater than the next node's value, the two values are swapped. This process repeats until one full pass makes no swaps, meaning the list is sorted. It sorts in place by swapping the `data` field of nodes rather than relinking them.

Time complexity: best O(n), average O(n²), worst O(n²). Space complexity: O(1).

### BubbleSort.java, lines 1-22: full class

```java
public class BubbleSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        boolean bertukar;
        do {
            bertukar = false;
            Node sementara = head;
            while (sementara.next != null) {
                if (sementara.data > sementara.next.data) {
                    int simpan = sementara.data;
                    sementara.data = sementara.next.data;
                    sementara.next.data = simpan;
                    bertukar = true;
                }
                sementara = sementara.next;
            }
        } while (bertukar);
        return head;
    }
}
```

- If the list is empty or has only one node, it is returned as is.
- `bertukar` tracks whether any swap happened in the current pass.
- The outer `do-while` loop keeps repeating until a full pass completes without any swap.
- The inner `while` loop walks every adjacent pair and swaps their data values if they are out of order.
- When `bertukar` stays `false` after a full pass, the list is sorted and the loop ends.

---

## 4. SelectionSort.java

Selection Sort walks through the list and finds the smallest value in the remaining unsorted portion. That smallest value is swapped into the current position. This repeats for every position from left to right until the whole list is sorted.

Time complexity: best O(n²), average O(n²), worst O(n²). Space complexity: O(1).

### SelectionSort.java, lines 1-23: full class

```java
public class SelectionSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node sementara = head;
        while (sementara != null) {
            Node terkecil = sementara;
            Node cari = sementara.next;
            while (cari != null) {
                if (cari.data < terkecil.data) {
                    terkecil = cari;
                }
                cari = cari.next;
            }
            int simpan = sementara.data;
            sementara.data = terkecil.data;
            terkecil.data = simpan;
            sementara = sementara.next;
        }
        return head;
    }
}
```

- `sementara` moves through each position in the list from left to right.
- For each position, `terkecil` starts at `sementara` and `cari` scans all nodes to its right.
- If a node with a smaller value is found, `terkecil` is updated to point to it.
- After the inner scan, the data of `sementara` and `terkecil` are swapped.
- This places the smallest remaining value into the correct position each pass.

---

## 5. InsertionSort.java

Insertion Sort builds a new sorted list one node at a time. Each node taken from the original list is inserted into the correct position in the growing sorted list. It works by relinking nodes rather than swapping data.

Time complexity: best O(n), average O(n²), worst O(n²). Space complexity: O(1).

### InsertionSort.java, lines 1-25: full class

```java
public class InsertionSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node terurut = null;
        Node sementara = head;
        while (sementara != null) {
            Node berikutnya = sementara.next;
            if (terurut == null || terurut.data >= sementara.data) {
                sementara.next = terurut;
                terurut = sementara;
            } else {
                Node cari = terurut;
                while (cari.next != null && cari.next.data < sementara.data) {
                    cari = cari.next;
                }
                sementara.next = cari.next;
                cari.next = sementara;
            }
            sementara = berikutnya;
        }
        return terurut;
    }
}
```

- `terurut` is the head of the growing sorted list, starting as `null`.
- Each iteration takes `sementara` from the original list, saves the next node in `berikutnya`, then inserts `sementara` into the right position.
- If `terurut` is empty or the current node belongs at the front, it is prepended to `terurut`.
- Otherwise, `cari` walks the sorted list to find the correct insertion spot, and the node is linked in.
- The original head advances using `berikutnya` each iteration.

---

## 6. MergeSort.java

Merge Sort splits the list in half recursively until each part has one node, then merges the parts back together in sorted order. It is one of the most efficient sorting algorithms for linked lists because splitting and merging work naturally with node pointers.

Time complexity: best O(n log n), average O(n log n), worst O(n log n). Space complexity: O(log n) due to recursion stack.

### MergeSort.java, lines 1-12: urutkan method

```java
public class MergeSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node tengah = cariTengah(head);
        Node kanan = tengah.next;
        tengah.next = null;
        Node kiri = urutkan(head);
        kanan = urutkan(kanan);
        return gabung(kiri, kanan);
    }
```

- Base case: a list with zero or one node is already sorted.
- `cariTengah` finds the middle node using the slow-fast pointer technique.
- The list is split into left (`head` to `tengah`) and right (`kanan` to end) by setting `tengah.next = null`.
- Both halves are sorted recursively, then merged together.

### MergeSort.java, lines 14-22: cariTengah helper

```java
    static Node cariTengah(Node head) {
        Node lambat = head;
        Node cepat = head.next;
        while (cepat != null && cepat.next != null) {
            lambat = lambat.next;
            cepat = cepat.next.next;
        }
        return lambat;
    }
```

- `lambat` moves one step at a time; `cepat` moves two steps at a time.
- When `cepat` reaches the end, `lambat` is at the middle of the list.
- This is the slow-fast (tortoise and hare) pointer technique.

### MergeSort.java, lines 24-41: gabung helper

```java
    static Node gabung(Node kiri, Node kanan) {
        if (kiri == null) {
            return kanan;
        }
        if (kanan == null) {
            return kiri;
        }
        Node hasil;
        if (kiri.data <= kanan.data) {
            hasil = kiri;
            hasil.next = gabung(kiri.next, kanan);
        } else {
            hasil = kanan;
            hasil.next = gabung(kiri, kanan.next);
        }
        return hasil;
    }
}
```

- If either list is empty, the other list is returned directly.
- The smaller of the two current head values becomes the head of the merged result.
- The function recurses to merge the rest, linking the result back via `.next`.

---

## 7. QuickSort.java

Quick Sort picks a pivot value and partitions all nodes into three groups: nodes less than the pivot, nodes equal to the pivot, and nodes greater than the pivot. It then recursively sorts the smaller and larger groups and joins all three groups back together.

Time complexity: best O(n log n), average O(n log n), worst O(n²). Space complexity: O(log n) due to recursion stack.

### QuickSort.java, lines 1-7: urutkan method

```java
public class QuickSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        return bantu(head);
    }
```

- Base case: an empty or single-node list is already sorted.
- Delegates the actual work to the `bantu` helper.

### QuickSort.java, lines 9-59: bantu method (partition and recurse)

```java
    static Node bantu(Node kepala) {
        if (kepala == null || kepala.next == null) {
            return kepala;
        }

        int nilaiPivot = kepala.data;
        Node lebihKecil = null;
        Node lebihBesar = null;
        Node sama = null;
        Node ekorKecil = null;
        Node ekorBesar = null;
        Node ekorSama = null;

        Node sementara = kepala;
        while (sementara != null) {
            Node berikutnya = sementara.next;
            sementara.next = null;
            if (sementara.data < nilaiPivot) {
                if (lebihKecil == null) {
                    lebihKecil = sementara;
                    ekorKecil = sementara;
                } else {
                    ekorKecil.next = sementara;
                    ekorKecil = sementara;
                }
            } else if (sementara.data > nilaiPivot) {
                if (lebihBesar == null) {
                    lebihBesar = sementara;
                    ekorBesar = sementara;
                } else {
                    ekorBesar.next = sementara;
                    ekorBesar = sementara;
                }
            } else {
                if (sama == null) {
                    sama = sementara;
                    ekorSama = sementara;
                } else {
                    ekorSama.next = sementara;
                    ekorSama = sementara;
                }
            }
            sementara = berikutnya;
        }

        lebihKecil = bantu(lebihKecil);
        lebihBesar = bantu(lebihBesar);

        Node hasil = gabung(lebihKecil, sama, lebihBesar);
        return hasil;
    }
```

- The first node's value is chosen as the pivot.
- Every node is unlinked and placed into one of three lists: `lebihKecil`, `sama`, or `lebihBesar`.
- Tail pointers (`ekorKecil`, `ekorBesar`, `ekorSama`) allow each sub-list to be built in O(1) per node.
- After partitioning, `lebihKecil` and `lebihBesar` are sorted recursively, then all three are joined.

### QuickSort.java, lines 61-81: gabung helper

```java
    static Node gabung(Node kecil, Node sama, Node besar) {
        Node kepala = null;
        Node ekor = null;

        Node[] bagian = {kecil, sama, besar};
        for (Node bagianSaat : bagian) {
            Node sementara = bagianSaat;
            while (sementara != null) {
                if (kepala == null) {
                    kepala = sementara;
                    ekor = sementara;
                } else {
                    ekor.next = sementara;
                    ekor = sementara;
                }
                sementara = sementara.next;
            }
        }
        return kepala;
    }
}
```

- Joins the three sub-lists (`kecil`, `sama`, `besar`) one after another into a single list.
- Walks each sub-list in order, appending every node to the result using a tail pointer `ekor`.
- Returns the head of the combined list.

---

## 8. ShellSort.java

Shell Sort is an improvement of Insertion Sort. Instead of comparing only adjacent nodes, it first compares nodes that are far apart (separated by a large gap), then gradually reduces the gap. By the time the gap is 1, the list is nearly sorted and Insertion Sort finishes quickly.

Time complexity: best O(n log n), average O(n log² n), worst O(n²). Space complexity: O(1).

### ShellSort.java, lines 1-46: urutkan method

```java
public class ShellSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        int panjang = 0;
        Node sementara = head;
        while (sementara != null) {
            panjang++;
            sementara = sementara.next;
        }

        int jarak = 1;
        while (jarak < panjang / 3) {
            jarak = jarak * 3 + 1;
        }

        while (jarak >= 1) {
            Node luar = head;
            int indeksLuar = 0;
            while (luar != null) {
                if (indeksLuar >= jarak) {
                    Node nodeSaat = luar;
                    int indeksSaat = indeksLuar;
                    while (indeksSaat >= jarak) {
                        Node nodeMundur = ambilNode(head, indeksSaat - jarak);
                        if (nodeMundur.data > nodeSaat.data) {
                            int simpan = nodeMundur.data;
                            nodeMundur.data = nodeSaat.data;
                            nodeSaat.data = simpan;
                            nodeSaat = nodeMundur;
                            indeksSaat = indeksSaat - jarak;
                        } else {
                            break;
                        }
                    }
                }
                luar = luar.next;
                indeksLuar++;
            }
            jarak = jarak / 3;
        }

        return head;
    }
```

- First the list length `panjang` is counted by walking the list.
- The initial gap `jarak` is computed using the Knuth sequence (3k+1) so it starts large.
- The outer loop decreases `jarak` by dividing by 3 each pass until it reaches 0.
- For each gap, `luar` visits every node by index. When the index is at least `jarak`, the insertion-sort-like inner loop compares the current node with the node `jarak` steps behind it and swaps their data values if needed, then moves back.

### ShellSort.java, lines 48-57: ambilNode helper

```java
    static Node ambilNode(Node head, int indeks) {
        Node sementara = head;
        int i = 0;
        while (i < indeks) {
            sementara = sementara.next;
            i++;
        }
        return sementara;
    }
}
```

- Walks from the head to the node at position `indeks` (zero-based).
- Returns that node so the caller can read or modify its `data`.

---

## Program Output

Every algorithm produces the same correctly sorted list: `7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null`.

```text
Data Awal:
64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null

=============================
Bubble Sort
=============================
Sebelum : 64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null
Sesudah : 7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null

=============================
Selection Sort
=============================
Sebelum : 64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null
Sesudah : 7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null

=============================
Insertion Sort
=============================
Sebelum : 64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null
Sesudah : 7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null

=============================
Merge Sort
=============================
Sebelum : 64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null
Sesudah : 7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null

=============================
Quick Sort
=============================
Sebelum : 64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null
Sesudah : 7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null

=============================
Shell Sort
=============================
Sebelum : 64 -> 25 -> 12 -> 22 -> 11 -> 90 -> 25 -> 7 -> 58 -> 33 -> null
Sesudah : 7 -> 11 -> 12 -> 22 -> 25 -> 25 -> 33 -> 58 -> 64 -> 90 -> null

```
