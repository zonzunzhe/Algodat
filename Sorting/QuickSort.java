public class QuickSort {
    public static Node urutkan(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        return bantu(head);
    }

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
