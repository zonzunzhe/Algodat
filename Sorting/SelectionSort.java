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
