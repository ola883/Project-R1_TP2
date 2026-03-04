package nomor2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Queue antrian = new Queue();
        Stack riwayat = new Stack();

        int pilihan;

        do {
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = Integer.parseInt(input.nextLine());

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan Nomor Antrian: ");
                    String nomor = input.nextLine();

                    System.out.print("Masukkan Nama Pelanggan: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan Total Belanja: ");
                    double total = Double.parseDouble(input.nextLine());

                    antrian.enqueue(nomor, nama, total);
                    break;

                case 2:
                    Node dilayani = antrian.dequeue();

                    if (dilayani == null) {
                        System.out.println("Tidak ada pelanggan untuk dilayani.");
                    } else {
                        System.out.println("Melayani pelanggan "
                                + dilayani.nomorAntrian + " ("
                                + dilayani.namaPelanggan + ")");
                        riwayat.push(dilayani);
                    }
                    break;

                case 3:
                    antrian.display();
                    break;

                case 4:
                    riwayat.display();
                    break;

                case 5:
                    if (antrian.getSize() < 5) {
                        System.out.println("⚠ Minimal harus ada 5 pelanggan dalam antrian sebelum keluar.");
                    } else {
                        System.out.println("Program selesai.");
                    }
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (pilihan != 5 || antrian.getSize() < 5);

        input.close();
    }
}