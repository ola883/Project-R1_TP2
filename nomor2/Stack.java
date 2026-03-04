package nomor2;

// Class Stack untuk menyimpan riwayat transaksi (LIFO)
public class Stack {

    Node top;
    int size = 0;

    // Push → Simpan transaksi ke riwayat
    public void push(Node data) {

        data.next = top;
        top = data;
        size++;

        System.out.println("Transaksi disimpan ke riwayat.");
    }

    // Tampilkan riwayat transaksi
    public void display() {

        if (top == null) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }

        Node temp = top;
        System.out.println("=== RIWAYAT TRANSAKSI (Terbaru ke Lama) ===");

        while (temp != null) {
            System.out.println("Nomor: " + temp.nomorAntrian +
                    " | Nama: " + temp.namaPelanggan +
                    " | Total: " + temp.totalBelanja);
            temp = temp.next;
        }
    }
}