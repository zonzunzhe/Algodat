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
