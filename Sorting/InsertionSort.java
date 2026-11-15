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
