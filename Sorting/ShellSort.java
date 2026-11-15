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
