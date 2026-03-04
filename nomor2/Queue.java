package nomor2;

// Class Queue untuk antrian pelanggan (FIFO)
public class Queue {

    Node front, rear;
    int size = 0;
    final int MAX = 5;

    // Enqueue → Tambah pelanggan ke antrian
    public void enqueue(String nomor, String nama, double total) {

        if (size >= MAX) {
            System.out.println("Antrian penuh! Maksimal 5 pelanggan.");
            return;
        }

        Node baru = new Node(nomor, nama, total);

        if (front == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }

        size++;
        System.out.println("Data pelanggan ditambahkan ke antrian!");
    }

    // Dequeue → Layani pelanggan terdepan
    public Node dequeue() {

        if (front == null) {
            return null;
        }

        Node temp = front;
        front = front.next;
        size--;

        if (front == null) {
            rear = null;
        }

        return temp;
    }

    // Tampilkan antrian saat ini
    public void display() {

        if (front == null) {
            System.out.println("Antrian kosong.");
            return;
        }

        Node temp = front;
        System.out.println("=== DAFTAR ANTRIAN ===");

        while (temp != null) {
            System.out.println("Nomor: " + temp.nomorAntrian +
                    " | Nama: " + temp.namaPelanggan +
                    " | Total: " + temp.totalBelanja);
            temp = temp.next;
        }
    }

    public int getSize() {
        return size;
    }
}