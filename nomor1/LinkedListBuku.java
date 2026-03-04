package nomor1;

// Class Single Linked List
public class LinkedListBuku {

    Node head;

    // Tambah Buku (Push di akhir)
    public void tambahBuku(String kode, String judul, String penulis) {

        if (kode.length() > 5) {
            System.out.println("Kode buku maksimal 5 karakter!");
            return;
        }

        Node baru = new Node(kode, judul, penulis);

        if (head == null) {
            head = baru;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = baru;
        }

        System.out.println("Data berhasil ditambahkan!");
    }

    // Hapus Buku (Pop terakhir)
    public void hapusBuku() {

        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }

        System.out.println("Data terakhir berhasil dihapus.");
    }

    // Cari Buku
    public void cariBuku(String kode) {

        Node temp = head;

        while (temp != null) {
            if (temp.kodeBuku.equalsIgnoreCase(kode)) {
                System.out.println("Buku ditemukan:");
                System.out.println("Kode: " + temp.kodeBuku);
                System.out.println("Judul: " + temp.judul);
                System.out.println("Penulis: " + temp.penulis);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Buku tidak ditemukan.");
    }

    // Tampilkan semua buku
    public void tampilkanSemua() {

        if (head == null) {
            System.out.println("Daftar buku kosong.");
            return;
        }

        Node temp = head;
        int jumlah = 0;

        System.out.println("Daftar Buku:");

        while (temp != null) {
            System.out.println("Kode: " + temp.kodeBuku +
                    " | Judul: " + temp.judul +
                    " | Penulis: " + temp.penulis);
            jumlah++;
            temp = temp.next;
        }

        System.out.println("Total Buku: " + jumlah);

        if (jumlah < 5) {
            System.out.println("⚠ Minimal data seharusnya 5 buku.");
        }
    }
}