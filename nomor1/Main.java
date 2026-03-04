package nomor1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LinkedListBuku daftar = new LinkedListBuku();

        int pilihan;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = Integer.parseInt(input.nextLine());

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan Kode Buku: ");
                    String kode = input.nextLine();

                    System.out.print("Masukkan Judul: ");
                    String judul = input.nextLine();

                    System.out.print("Masukkan Penulis: ");
                    String penulis = input.nextLine();

                    daftar.tambahBuku(kode, judul, penulis);
                    break;

                case 2:
                    daftar.hapusBuku();
                    break;

                case 3:
                    System.out.print("Masukkan Kode Buku yang dicari: ");
                    String cari = input.nextLine();
                    daftar.cariBuku(cari);
                    break;

                case 4:
                    daftar.tampilkanSemua();
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan sistem.");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (pilihan != 5);

        input.close();
    }
}