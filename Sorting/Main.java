class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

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
