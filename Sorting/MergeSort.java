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

    static Node cariTengah(Node head) {
        Node lambat = head;
        Node cepat = head.next;
        while (cepat != null && cepat.next != null) {
            lambat = lambat.next;
            cepat = cepat.next.next;
        }
        return lambat;
    }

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
